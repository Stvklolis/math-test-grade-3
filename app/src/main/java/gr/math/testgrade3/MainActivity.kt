package gr.math.testgrade3

import android.os.Bundle
import android.content.Context
import android.print.*
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

data class Question(val chapter:Int,val prompt:String,val answer:String,val options:List<String>,val explanation:String,val type:String)

private val chapters = listOf(
    "Αριθμοί μέχρι το 1.000",
    "Προσθέσεις διψήφιων και τριψήφιων αριθμών",
    "Γεωμετρικά σχήματα και στερεά σώματα",
    "Πολλαπλασιασμός, προπαίδεια (Ι)",
    "Πολλαπλασιασμός, προπαίδεια (ΙΙ)",
    "Πολλαπλασιασμός και διαίρεση",
    "Επαναληπτικό μάθημα",
    "Μέτρηση μηκών με εκατοστά και χιλιοστά",
    "Στερεά σώματα – αναπτύγματα",
    "Αφαιρέσεις διψήφιων και τριψήφιων αριθμών",
    "Πολλαπλασιασμοί διψήφιου με μονοψήφιο αριθμό",
    "Προβλήματα",
    "Επαναληπτικό μάθημα",
    "Αριθμοί μέχρι το 3.000",
    "Προσθέσεις και αφαιρέσεις",
    "Χαράξεις με διαβήτη και χάρακα. Ορθές γωνίες",
    "Πολλαπλασιασμοί",
    "Διαιρέσεις",
    "Προβλήματα",
    "Επαναληπτικό μάθημα",
    "Κριτήριο αξιολόγησης",
    "Εισαγωγή στα απλά κλάσματα",
    "Οι κλασματικές μονάδες",
    "Οι κλασματικές μονάδες και οι απλοί κλασματικοί αριθμοί",
    "Ισοδύναμα κλάσματα",
    "Επαναληπτικό μάθημα",
    "Προσθέσεις και αφαιρέσεις με τετραψήφιους αριθμούς",
    "Προς τον πολλαπλασιασμό (Ι)",
    "Προς τον πολλαπλασιασμό (ΙΙ)",
    "Ο αλγόριθμος του πολλαπλασιασμού",
    "Προβλήματα",
    "Επαναληπτικό μάθημα",
    "Πολλαπλασιασμός και διαίρεση με το 10, το 100 και το 1.000",
    "Δεκαδικά κλάσματα",
    "Δεκαδικά κλάσματα και δεκαδικοί αριθμοί",
    "Δεκαδικοί αριθμοί",
    "Πρόσθεση και αφαίρεση με δεκαδικούς αριθμούς",
    "Επαναληπτικό μάθημα",
    "Κριτήριο αξιολόγησης",
    "Αριθμοί μέχρι το 7.000",
    "Μέτρηση μάζας",
    "Παζλ, πλακόστρωτα και μωσαϊκά",
    "Η συμμετρία",
    "Προβλήματα",
    "Επαναληπτικό μάθημα",
    "Πολλαπλασιασμοί",
    "Διαιρέσεις",
    "Μοτίβα",
    "Μέτρηση του χρόνου",
    "Μέτρηση της επιφάνειας",
    "Προβλήματα",
    "Επαναληπτικό μάθημα",
    "Αριθμοί μέχρι το 10.000",
    "Επαναληπτικό μάθημα στη γεωμετρία",
    "Διαιρέσεις (Ι)",
    "Διαιρέσεις (ΙΙ)",
    "Κλάσματα και δεκαδικοί",
    "Προβλήματα",
    "Επαναληπτικό μάθημα"
)

private fun questionBank(ch:Int):List<Question>{
    val list=mutableListOf<Question>()
    fun q(p:String,a:String,e:String,t:String="Άσκηση",o:List<String> = emptyList()){list.add(Question(ch,p,a,o,e,t))}
    when(ch){
        1,14 -> {
            val nums=if(ch==1) listOf(124,305,472,680,913,256,801,390,745,999) else listOf(1248,1739,2080,2654,3000,1876,1658,2406,2095,1999)
            nums.forEach { n -> val hundreds=(n/100)%10; q("Ποια είναι η αξία του ψηφίου των εκατοντάδων στον αριθμό "+n.toString()+"?",(hundreds*100).toString(),"Το ψηφίο των εκατοντάδων είναι "+hundreds.toString()+" και η αξία του είναι "+(hundreds*100).toString()+".") }
            q("Στον αριθμό 583, ποιο ψηφίο βρίσκεται στις δεκάδες;","8","Το 8 αντιστοιχεί σε 8 δεκάδες.","Πολλαπλής επιλογής",listOf("5","8","3","0"))
        }
        2,15 -> repeat(12){i-> val a=135+i*17; val b=24+i*9; val sub=ch==15 && i%2==1; q(if(sub)"Υπολόγισε: "+(a+b).toString()+" − "+b.toString()+" = …" else "Υπολόγισε: "+a.toString()+" + "+b.toString()+" = …",if(sub)a.toString() else (a+b).toString(),if(sub)(a+b).toString()+" − "+b.toString()+" = "+a.toString()+"." else a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Πράξη")}
        3,16 -> {
            val data=listOf(Triple("Πόσες πλευρές έχει ένα τρίγωνο?","3","Το τρίγωνο έχει 3 πλευρές."),Triple("Πόσες γωνίες έχει ένα ορθογώνιο?","4","Το ορθογώνιο έχει 4 γωνίες."),Triple("Ποιο στερεό έχει 6 τετράγωνες έδρες?","Κύβος","Ο κύβος έχει 6 ίσες τετράγωνες έδρες."),Triple("Πώς λέγεται η γωνία των 90 μοιρών?","Ορθή γωνία","Η γωνία των 90 μοιρών είναι ορθή."),Triple("Ποιο όργανο σχεδιάζει κύκλους?","Διαβήτης","Χρησιμοποιούμε διαβήτη."))
            data.forEach{q(it.first,it.second,it.third)}
            q("Αντιστοίχισε: ποιο σχήμα έχει 3 πλευρές?","Τρίγωνο","Το τρίγωνο έχει τρεις πλευρές.","Αντιστοίχιση",listOf("Τρίγωνο","Τετράγωνο","Κύκλος"))
            repeat(7){i->q("Σωστό ή λάθος: "+listOf("Ο κύκλος έχει κορυφές.","Το τετράγωνο έχει 4 ίσες πλευρές.","Ο κύβος είναι στερεό σώμα.")[i%3],listOf("Λάθος","Σωστό","Σωστό")[i%3],"Έλεγξε τα χαρακτηριστικά του σχήματος.","Σωστό/Λάθος",listOf("Σωστό","Λάθος"))}
        }
        4,5,17 -> repeat(12){i->val a=2+i%9;val b=2+(i*3)%9;q("Υπολόγισε: "+a.toString()+" × "+b.toString()+" = …",(a*b).toString(),a.toString()+" φορές το "+b.toString()+" ισούται με "+(a*b).toString()+".","Πολλαπλασιασμός")}
        6,18 -> repeat(12){i->val d=2+i%8;val v=2+(i*2)%9;q("Υπολόγισε: "+(d*v).toString()+" ÷ "+d.toString()+" = …",v.toString(),(d*v).toString()+" ÷ "+d.toString()+" = "+v.toString()+".","Διαίρεση")}
        8 -> listOf(Triple("Πόσα εκατοστά είναι 1 μέτρο?","100","1 μέτρο = 100 εκατοστά."),Triple("Πόσα χιλιοστά είναι 1 εκατοστό?","10","1 εκατοστό = 10 χιλιοστά."),Triple("Πόσα εκατοστά είναι 2 μέτρα?","200","2 μέτρα = 200 εκατοστά.")).forEach{q(it.first,it.second,it.third)}
        10 -> repeat(12){i->val a=425+i*31;val b=128+i*7;q("Υπολόγισε: "+a.toString()+" − "+b.toString()+" = …",(a-b).toString(),a.toString()+" − "+b.toString()+" = "+(a-b).toString()+".","Αφαίρεση")}
        49 -> listOf(Triple("Πόσες ημέρες έχει μία εβδομάδα?","7","Η εβδομάδα έχει 7 ημέρες."),Triple("Πόσους μήνες έχει ένα έτος?","12","Το έτος έχει 12 μήνες."),Triple("Πόσα λεπτά έχει μία ώρα?","60","Μία ώρα έχει 60 λεπτά.")).forEach{q(it.first,it.second,it.third)}
        48 -> listOf(Triple("Συνέχισε: 2, 4, 6, 8, …","10","Προσθέτουμε κάθε φορά 2."),Triple("Συνέχισε: 5, 10, 15, 20, …","25","Προσθέτουμε κάθε φορά 5.")).forEach{q(it.first,it.second,it.third)}

        9 -> listOf(Triple("Πόσες έδρες έχει ένας κύβος?","6","Ο κύβος έχει έξι τετράγωνες έδρες."),Triple("Πόσες κορυφές έχει ένας κύβος?","8","Ο κύβος έχει οκτώ κορυφές."),Triple("Ποιο στερεό έχει κυκλικές βάσεις?","Κύλινδρος","Ο κύλινδρος έχει δύο κυκλικές βάσεις.")).forEach{q(it.first,it.second,it.third)}
        11 -> repeat(12){i->val a=11+i%3;val b=2+i%8;q("Υπολόγισε: "+a.toString()+" × "+b.toString()+" = …",(a*b).toString(),a.toString()+" × "+b.toString()+" = "+(a*b).toString()+".","Πολλαπλασιασμός")}
        12,19 -> repeat(12){i->val a=24+i*5;val b=13+i*3;q("Ένα κατάστημα είχε "+a.toString()+" τετράδια και πούλησε "+b.toString()+". Πόσα έμειναν?",(a-b).toString(),a.toString()+" − "+b.toString()+" = "+(a-b).toString()+".","Πρόβλημα")}
        7,13,20,21,39 -> repeat(12){i->val a=120+i*11;val b=25+i*4;q("Επανάληψη: "+a.toString()+" + "+b.toString()+" = …",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Επανάληψη")}
        22,23,24,25,26,57 -> {
            val fractions=listOf(Triple("Πόσα ίσα μέρη έχει το κλάσμα 1/4?","4","Ο παρονομαστής δείχνει σε πόσα ίσα μέρη χωρίζεται το όλο."),Triple("Ποιο κλάσμα δείχνει το ένα από τα δύο ίσα μέρη?","1/2","Το ένα από τα δύο ίσα μέρη γράφεται 1/2."),Triple("Ποιο είναι μεγαλύτερο: 1/2 ή 1/4?","1/2","Το μισό είναι μεγαλύτερο από το ένα τέταρτο."),Triple("Πόσα τέταρτα κάνουν ένα ολόκληρο?","4","Τέσσερα τέταρτα ισούνται με ένα ολόκληρο."),Triple("Είναι τα 1/2 και 2/4 ισοδύναμα?","Ναι","Τα 1/2 και 2/4 παριστάνουν την ίδια ποσότητα."))
            fractions.forEach{q(it.first,it.second,it.third)}
        }
        27 -> repeat(12){i->val a=1240+i*113;val b=235+i*21;q("Υπολόγισε: "+a.toString()+" + "+b.toString()+" = …",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Πράξη")}
        28,29,30 -> repeat(12){i->val a=12+i;val b=3+i%7;q("Υπολόγισε: "+a.toString()+" × "+b.toString()+" = …",(a*b).toString(),"Πολλαπλασιάζουμε τις μονάδες και τις δεκάδες χωριστά.","Πολλαπλασιασμός")}
        31,44,51,58 -> repeat(12){i->val a=34+i*7;val b=16+i*3;q("Σε μια τάξη υπάρχουν "+a.toString()+" παιδιά και έρχονται ακόμη "+b.toString()+". Πόσα παιδιά είναι τώρα?",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Πρόβλημα")}
        32,38,45,52,59 -> repeat(12){i->val a=25+i*4;val b=7+i%5;q("Επανάληψη: "+a.toString()+" + "+b.toString()+" = …",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Επανάληψη")}
        33 -> listOf(Triple("Πόσο είναι 7 × 10?","70","Όταν πολλαπλασιάζουμε με το 10, προσθέτουμε ένα μηδενικό."),Triple("Πόσο είναι 8 × 100?","800","8 × 100 = 800."),Triple("Πόσο είναι 600 ÷ 10?","60","600 ÷ 10 = 60.")).forEach{q(it.first,it.second,it.third)}
        34,35,36,37 -> listOf(Triple("Πώς γράφεται το ένα δέκατο ως δεκαδικός αριθμός?","0,1","Το ένα δέκατο γράφεται 0,1."),Triple("Ποιο είναι μεγαλύτερο: 0,5 ή 0,2?","0,5","Τα πέντε δέκατα είναι περισσότερα από τα δύο δέκατα."),Triple("Υπολόγισε: 1,2 + 0,3","1,5","1,2 + 0,3 = 1,5."),Triple("Υπολόγισε: 2,0 − 0,5","1,5","2,0 − 0,5 = 1,5.")).forEach{q(it.first,it.second,it.third)}
        40,53 -> repeat(12){i->val n=1200+i*317;q("Ποια είναι η αξία του ψηφίου των εκατοντάδων στον αριθμό "+n.toString()+"?",(((n/100)%10)*100).toString(),"Το ψηφίο των εκατοντάδων βρίσκεται στην τρίτη θέση από δεξιά.")}
        41 -> listOf(Triple("Πόσα γραμμάρια είναι 1 κιλό?","1000","1 κιλό = 1.000 γραμμάρια."),Triple("Πόσα κιλά είναι 2.000 γραμμάρια?","2","2.000 γραμμάρια = 2 κιλά."),Triple("Ποια μονάδα είναι μεγαλύτερη: γραμμάριο ή κιλό?","Κιλό","Το κιλό είναι μεγαλύτερη μονάδα μάζας.")).forEach{q(it.first,it.second,it.third)}
        42,43,54 -> listOf(Triple("Πόσες πλευρές έχει ένα τετράγωνο?","4","Το τετράγωνο έχει τέσσερις ίσες πλευρές."),Triple("Ποιο σχήμα έχει άξονα συμμετρίας: τετράγωνο ή ακανόνιστο σχήμα?","Τετράγωνο","Το τετράγωνο έχει άξονες συμμετρίας."),Triple("Πόσες έδρες έχει ένας κύβος?","6","Ο κύβος έχει έξι έδρες.")).forEach{q(it.first,it.second,it.third)}
        46 -> repeat(12){i->val a=13+i;val b=2+i%8;q("Υπολόγισε: "+a.toString()+" × "+b.toString()+" = …",(a*b).toString(),a.toString()+" × "+b.toString()+" = "+(a*b).toString()+".","Πολλαπλασιασμός")}
        47,55,56 -> repeat(12){i->val d=3+i%7;val v=4+i%8;q("Υπολόγισε: "+(d*v).toString()+" ÷ "+d.toString()+" = …",v.toString(),(d*v).toString()+" ÷ "+d.toString()+" = "+v.toString()+".","Διαίρεση")}
        50 -> listOf(Triple("Πόσα τετραγωνάκια έχει ένα ορθογώνιο με 3 σειρές και 4 στήλες?","12","3 × 4 = 12 τετραγωνάκια."),Triple("Πώς υπολογίζουμε το εμβαδόν ορθογωνίου?","Μήκος × πλάτος","Πολλαπλασιάζουμε το μήκος με το πλάτος.")).forEach{q(it.first,it.second,it.third)}
        else -> repeat(12){i->val a=20+i*3;val b=4+i%6;q("Η Μαρία έχει "+a.toString()+" αυτοκόλλητα και παίρνει ακόμη "+b.toString()+". Πόσα έχει συνολικά?",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".","Πρόβλημα")}
    }
    val uniqueInitial=list.distinctBy{it.prompt}
    list.clear()
    list.addAll(uniqueInitial)
    while(list.size<12){
        val n=list.size+1
        when(ch){
            8 -> { val cm=25+n*10; q("Μετέτρεψε "+cm.toString()+" εκατοστά σε μέτρα και εκατοστά.",(cm/100).toString()+" μέτρο και "+(cm%100).toString()+" εκατοστά","100 εκατοστά κάνουν 1 μέτρο.") }
            3,9,16,42,43,54 -> { val items=listOf(Triple("Πόσες πλευρές έχει ένα πεντάγωνο?","5","Το πεντάγωνο έχει πέντε πλευρές."),Triple("Πόσες κορυφές έχει ένα τρίγωνο?","3","Το τρίγωνο έχει τρεις κορυφές."),Triple("Ποιο στερεό έχει μία καμπύλη επιφάνεια και δύο κυκλικές βάσεις?","Κύλινδρος","Ο κύλινδρος έχει δύο κυκλικές βάσεις.")); val item=items[n%items.size]; q(item.first,item.second,item.third) }
            10 -> { val a=560+n*17; val b=120+n*5; q("Υπολόγισε: "+a.toString()+" − "+b.toString()+" = …",(a-b).toString(),a.toString()+" − "+b.toString()+" = "+(a-b).toString()+".","Αφαίρεση") }
            12,19,31,44,51,58 -> { val a=35+n*4; val b=12+n*2; q("Ένα παιδί έχει "+a.toString()+" κάρτες και χαρίζει "+b.toString()+". Πόσες του μένουν?",(a-b).toString(),a.toString()+" − "+b.toString()+" = "+(a-b).toString()+".","Πρόβλημα") }
            22,23,24,25,26,57 -> { val den=2+n%4; q("Σε πόσα ίσα μέρη χωρίζεται το όλο στο κλάσμα 1/"+den.toString()+"? ",den.toString(),"Ο παρονομαστής δείχνει τα ίσα μέρη.") }
            34,35,36,37 -> { val a=n/10.0; val b=0.1; val result=String.format(java.util.Locale.US,"%.1f",a+b).replace('.',','); q("Υπολόγισε: "+String.format(java.util.Locale.US,"%.1f",a).replace('.',',').toString()+" + 0,1 = …",result,"Προσθέτουμε τα δέκατα.") }
            41 -> { val grams=500+n*100; q("Πόσα γραμμάρια είναι "+(grams/1000.0).toString()+" κιλά?",grams.toString(),"1 κιλό = 1.000 γραμμάρια.") }
            48 -> { val start=n*2; q("Συνέχισε το μοτίβο: "+start.toString()+", "+(start+2).toString()+", "+(start+4).toString()+", …",(start+6).toString(),"Προσθέτουμε κάθε φορά 2.") }
            49 -> { val hours=n%12+1; q("Πόσα λεπτά είναι "+hours.toString()+" ώρες?",(hours*60).toString(),hours.toString()+" × 60 = "+(hours*60).toString()+" λεπτά.") }
            50 -> { val length=n+2; val width=n+1; q("Υπολόγισε την επιφάνεια ορθογωνίου με μήκος "+length.toString()+" και πλάτος "+width.toString()+" μονάδες.",(length*width).toString(),length.toString()+" × "+width.toString()+" = "+(length*width).toString()+".") }
            1,14,40,53 -> { val value=100+n*100; q("Ποια είναι η αξία του ψηφίου των εκατοντάδων στον αριθμό "+(value+35).toString()+"?",value.toString(),"Το ψηφίο των εκατοντάδων έχει αξία "+value.toString()+".") }
            else -> { val a=20+n*3; val b=4+n%6; q("Υπολόγισε: "+a.toString()+" + "+b.toString()+" = …",(a+b).toString(),a.toString()+" + "+b.toString()+" = "+(a+b).toString()+".") }
        }
    }
    return list.distinctBy{it.prompt}.take(12)
}

class MainActivity:ComponentActivity(){
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{AppScreen(this)}}
}

@Composable
private fun AppScreen(context:Context){
    var selected by remember{mutableStateOf(setOf<Int>())}
    var student by remember{mutableStateOf("")}
    var countText by remember{mutableStateOf("10")}
    var test by remember{mutableStateOf(listOf<Question>())}
    var responses by remember{mutableStateOf(mapOf<Int,String>())}
    var started by remember{mutableStateOf(false)}
    var previewing by remember{mutableStateOf(false)}
    var finished by remember{mutableStateOf(false)}
    val maximum=selected.sumOf{questionBank(it).size}
    val count=countText.toIntOrNull()?:0
    val score=if(test.isEmpty())0 else test.indices.count{responses[it].orEmpty().trim().equals(test[it].answer,true)}*100/test.size
    MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF245B8F),secondary=Color(0xFF4F8A78))){
        Scaffold(topBar={Surface(color=MaterialTheme.colorScheme.primary){Text("ΤΕΣΤ ΜΑΘΗΜΑΤΙΚΩΝ Γ΄ ΔΗΜΟΤΙΚΟΥ",Modifier.fillMaxWidth().padding(18.dp),color=Color.White,fontWeight=FontWeight.Bold,fontSize=17.sp)}}){padding->
            when{
                previewing && !started -> {
                    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
                        item{Text("Προεπισκόπηση τεστ: "+student,style=MaterialTheme.typography.titleLarge)}
                        item{Text("Έλεγξε τις ερωτήσεις και εκτύπωσε το τεστ μαζί με τις απαντήσεις πριν ξεκινήσει το παιδί.",style=MaterialTheme.typography.bodyMedium)}
                        items(test.indices.toList()){i->val item=test[i];Card(Modifier.fillMaxWidth()){Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){
                            Text((i+1).toString()+". "+item.prompt,fontWeight=FontWeight.SemiBold)
                            if(item.options.isNotEmpty()) item.options.forEach{Text("○ "+it)}
                            else Text("Απάντηση: ______________________________")
                        }}}
                        item{Button(onClick={printA4Combined(context,student,test)},modifier=Modifier.fillMaxWidth()){Text("Εκτύπωση τεστ + απαντήσεις Α4")}}
                        item{OutlinedButton(onClick={printA4(context,student,test,false)},modifier=Modifier.fillMaxWidth()){Text("Εκτύπωση μόνο του τεστ")}}
                        item{Button(onClick={previewing=false;started=true;finished=false},modifier=Modifier.fillMaxWidth()){Text("Έναρξη τεστ από το παιδί")}}
                        item{TextButton(onClick={previewing=false;test=emptyList()},modifier=Modifier.fillMaxWidth()){Text("Επιστροφή στις επιλογές")}}
                    }
                }
                started && !finished -> LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
                    item{Text("Μαθητής/τρια: "+student,style=MaterialTheme.typography.titleLarge)}
                    items(test.indices.toList()){i->val item=test[i];Card(Modifier.fillMaxWidth()){Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
                        Text(item.type,fontSize=11.sp,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.Bold);Text((i+1).toString()+". "+item.prompt,fontWeight=FontWeight.SemiBold)
                        if(item.options.isNotEmpty()) item.options.forEach{option->Row(verticalAlignment=Alignment.CenterVertically){RadioButton(selected=responses[i]==option,onClick={responses=responses+(i to option)});Text(option)}}
                        else OutlinedTextField(value=responses[i]?: "",onValueChange={responses=responses+(i to it)},label={Text("Η απάντησή σου")},modifier=Modifier.fillMaxWidth())
                    }}}
                    item{Button(onClick={finished=true},modifier=Modifier.fillMaxWidth()){Text("Ολοκλήρωση τεστ")}}
                }
                finished -> {
                    val wrong=test.indices.filter{!responses[it].orEmpty().trim().equals(test[it].answer,true)}
                    LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
                        item{Text("Αποτελέσματα: "+student,style=MaterialTheme.typography.headlineSmall)}
                        item{Text("Βαθμολογία: "+score.toString()+" / 100",style=MaterialTheme.typography.headlineMedium,color=MaterialTheme.colorScheme.primary)}
                        item{Text("Σωστές: "+(test.size-wrong.size).toString()+"   Λανθασμένες: "+wrong.size)}
                        item{Text("Κεφάλαια για εξάσκηση: "+(wrong.map{chapters[test[it].chapter-1]}.distinct().joinToString(", ").ifBlank{"Κανένα"}))}
                        items(test.indices.toList()){i->val item=test[i];Card{Column(Modifier.padding(12.dp)){Text((i+1).toString()+". "+item.prompt,fontWeight=FontWeight.Bold);Text("Η απάντησή σου: "+responses[i].orEmpty());Text("Σωστή απάντηση: "+item.answer,color=MaterialTheme.colorScheme.primary);Text("Λύση: "+item.explanation)}}}
                        item{Button(onClick={printA4(context,student,test,false)},modifier=Modifier.fillMaxWidth()){Text("Εκτύπωση τεστ Α4")};Button(onClick={printA4(context,student,test,true)},modifier=Modifier.fillMaxWidth()){Text("Εκτύπωση απαντήσεων και λύσεων")};OutlinedButton(onClick={started=false;finished=false;test=emptyList();responses=emptyMap()},modifier=Modifier.fillMaxWidth()){Text("Νέο τεστ")}}
                    }
                }
                else -> Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
                    Text("Επίλεξε κεφάλαια",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
                    Text("Διαθέσιμες ερωτήσεις: "+maximum,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.Bold)
                    chapters.forEachIndexed{i,name->Row(verticalAlignment=Alignment.CenterVertically){Checkbox(checked=(i+1) in selected,onCheckedChange={v->selected=if(v)selected+(i+1) else selected-(i+1)});Text((i+1).toString()+". "+name,Modifier.weight(1f));Text(questionBank(i+1).size.toString(),color=Color.Gray)}}
                    OutlinedTextField(value=student,onValueChange={student=it},label={Text("Όνομα παιδιού (υποχρεωτικό)")},modifier=Modifier.fillMaxWidth(),singleLine=true)
                    OutlinedTextField(value=countText,onValueChange={countText=it.filter{c->c.isDigit()}},label={Text("Πλήθος ερωτήσεων")},modifier=Modifier.fillMaxWidth(),singleLine=true)
                    Text("Μέγιστο: "+maximum)
                    Button(onClick={test=selected.flatMap{questionBank(it)}.shuffled().take(count);responses=emptyMap();started=false;finished=false;previewing=true},enabled=student.isNotBlank()&&selected.isNotEmpty()&&count in 1..maximum,modifier=Modifier.fillMaxWidth()){Text("Δημιουργία τεστ")}
                    Text("Λειτουργεί χωρίς σύνδεση στο Internet.",style=MaterialTheme.typography.bodySmall,color=Color.Gray)
                }
            }
        }
    }
}

private fun printA4(context:Context,student:String,questions:List<Question>,solutions:Boolean){
    val manager=context.getSystemService(Context.PRINT_SERVICE) as PrintManager
    manager.print(if(solutions)"Λύσεις - "+student else "Τεστ - "+student,NativePdfAdapter(student,questions,solutions),PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setMinMargins(PrintAttributes.Margins(36,36,36,36)).build())
}
private fun printA4Combined(context:Context,student:String,questions:List<Question>){
    val manager=context.getSystemService(Context.PRINT_SERVICE) as PrintManager
    manager.print("Τεστ και απαντήσεις - "+student,NativePdfAdapter(student,questions,false,true),PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).setMinMargins(PrintAttributes.Margins(36,36,36,36)).build())
}
private class NativePdfAdapter(private val student:String,private val questions:List<Question>,private val solutions:Boolean,private val combined:Boolean=false):PrintDocumentAdapter(){
    private val normal=Paint(Paint.ANTI_ALIAS_FLAG).apply{textSize=11f;color=android.graphics.Color.BLACK}
    private val heading=Paint(normal).apply{typeface=Typeface.create(Typeface.DEFAULT,Typeface.BOLD);textSize=15f}
    private val maxContentY=785f
    private val contentStartY=120f

    private fun lineCount(text:String):Int = maxOf(1,(text.length+77)/78)

    private fun questionHeight(index:Int,showSolutions:Boolean):Float{
        val q=questions[index]
        val promptHeight=lineCount((index+1).toString()+". "+q.prompt)*20f
        val answerHeight=if(showSolutions) lineCount("Απάντηση: "+q.answer)*20f else 34f
        val explanationHeight=if(showSolutions) lineCount("Λύση: "+q.explanation)*20f else 0f
        return promptHeight+answerHeight+explanationHeight+8f
    }

    private fun buildPageRanges(showSolutions:Boolean):List<Pair<Int,Int>>{
        if(questions.isEmpty()) return listOf(0 to 0)
        val result=mutableListOf<Pair<Int,Int>>()
        var start=0
        var used=contentStartY
        for(index in questions.indices){
            val height=questionHeight(index,showSolutions)
            if(index>start && used+height>maxContentY){
                result+=start to index
                start=index
                used=contentStartY
            }
            used+=height
        }
        result+=start to questions.size
        return result
    }

    private val testPages=buildPageRanges(false)
    private val solutionPages=buildPageRanges(true)
    private val pageEntries:List<Pair<Boolean,Pair<Int,Int>>> = when{
        combined -> testPages.map{false to it}+solutionPages.map{true to it}
        solutions -> solutionPages.map{true to it}
        else -> testPages.map{false to it}
    }
    private val pageCount=pageEntries.size

    override fun onLayout(oldAttributes:PrintAttributes?,newAttributes:PrintAttributes?,cancellationSignal:CancellationSignal,callback:LayoutResultCallback,extras:Bundle?){
        callback.onLayoutFinished(PrintDocumentInfo.Builder("MathTest.pdf").setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT).setPageCount(pageCount).build(),true)
    }

    override fun onWrite(pages:Array<out PageRange>,destination:ParcelFileDescriptor,cancellationSignal:CancellationSignal,callback:WriteResultCallback){
        val pdf=PdfDocument()
        try{
            val selectedPages=pages.flatMap{range->(range.start..range.end).toList()}.filter{it in pageEntries.indices}
            for(pageIndex in selectedPages){
                if(cancellationSignal.isCanceled){callback.onWriteCancelled();return}
                val (showSolutions,range)=pageEntries[pageIndex]
                val page=pdf.startPage(PdfDocument.PageInfo.Builder(595,842,pageIndex+1).create())
                val canvas=page.canvas
                var y=48f
                fun draw(text:String,bold:Boolean=false){
                    val paint=if(bold)heading else normal
                    var remaining=text
                    while(remaining.length>78){
                        canvas.drawText(remaining.take(78),42f,y,paint)
                        remaining=remaining.drop(78)
                        y+=17f
                    }
                    canvas.drawText(remaining,42f,y,paint)
                    y+=20f
                }
                draw(if(showSolutions)"ΦΥΛΛΟ ΑΠΑΝΤΗΣΕΩΝ ΚΑΙ ΛΥΣΕΩΝ" else "ΤΕΣΤ ΜΑΘΗΜΑΤΙΚΩΝ Γ΄ ΔΗΜΟΤΙΚΟΥ",true)
                draw("Όνομα παιδιού: "+student)
                draw("Ημερομηνία: ____ / ____ / ______")
                y+=12f
                for(i in range.first until range.second){
                    val q=questions[i]
                    draw((i+1).toString()+". "+q.prompt,true)
                    if(showSolutions){
                        draw("Απάντηση: "+q.answer)
                        draw("Λύση: "+q.explanation)
                    }else{
                        draw("Απάντηση: __________________________________________________")
                        y+=14f
                    }
                    y+=8f
                }
                val footer=Paint(normal).apply{textSize=9f}
                canvas.drawText("Σελίδα "+(pageIndex+1).toString()+" από "+pageCount,480f,815f,footer)
                pdf.finishPage(page)
            }
            pdf.writeTo(java.io.FileOutputStream(destination.fileDescriptor))
            callback.onWriteFinished(selectedPages.map{PageRange(it,it)}.toTypedArray())
        }catch(e:Exception){
            callback.onWriteFailed(e.message)
        }finally{
            pdf.close()
        }
    }
}
