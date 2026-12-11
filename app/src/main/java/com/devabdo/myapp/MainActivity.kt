package com.devabdo.myapp

/*
 * تطبيق «أسئلة متنوعة» — ملف واحد.
 * الصقه في قسم «كوتلين» جوه محرر كوتلين، وبعدها اضغط «ابنِ APK على GitHub».
 * سطر package بيتضاف تلقائي من التطبيق، فمتحطوش هنا.
 * عايز تغيّر الأسئلة؟ كلها في QuizData تحت، والإجابة الصح محددة بـ correct = رقم الخيار (0 = أول خيار).
 */

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

/** سؤال واحد: أربع اختيارات، والإجابة الصح محددة برقم الخيار. */
data class Question(
    val category: String,
    val text: String,
    val choices: List<String>,
    val correct: Int,
    val why: String
)

object QuizData {

    val questions: List<Question> = listOf(
        Question(
            "فضاء", "إيه أقرب كوكب للشمس؟",
            listOf("عطارد", "الزهرة", "الأرض", "المريخ"), 0,
            "عطارد هو الأقرب، وبعده الزهرة."
        ),
        Question(
            "فضاء", "كام كوكب في المجموعة الشمسية بعد ما اتشال بلوتو؟",
            listOf("سبعة", "تمانية", "تسعة", "عشرة"), 1,
            "من ٢٠٠٦ المجموعة الشمسية بقت تمانية كواكب."
        ),
        Question(
            "فضاء", "الكوكب المعروف بالكوكب الأحمر هو…",
            listOf("المشتري", "زحل", "المريخ", "نبتون"), 2,
            "لون المريخ أحمر بسبب أكسيد الحديد في ترابه."
        ),
        Question(
            "علوم", "النبات بياخد أنهي غاز من الهوا في البناء الضوئي؟",
            listOf("الأكسجين", "النيتروجين", "ثاني أكسيد الكربون", "الهيدروجين"), 2,
            "النبات بياخد ثاني أكسيد الكربون وبيطلع أكسجين."
        ),
        Question(
            "علوم", "الوحدة الدولية لقياس شدة التيار الكهربي هي…",
            listOf("الفولت", "الأمبير", "الأوم", "الواط"), 1,
            "الأمبير للتيار، والفولت للجهد، والأوم للمقاومة."
        ),
        Question(
            "علوم", "الغاز الأكثر وفرة في الغلاف الجوي بتاع الأرض هو…",
            listOf("الأكسجين", "النيتروجين", "ثاني أكسيد الكربون", "الأرجون"), 1,
            "النيتروجين حوالي ٧٨٪ والأكسجين حوالي ٢١٪."
        ),
        Question(
            "أحياء", "أطول عظمة في جسم الإنسان هي…",
            listOf("عظمة الفخذ", "عظمة الساق", "عظمة العضد", "الفقرة القطنية"), 0,
            "عظمة الفخذ (Femur) هي الأطول والأقوى."
        ),
        Question(
            "أحياء", "كام سن للإنسان البالغ؟",
            listOf("٢٨", "٣٠", "٣٢", "٣٦"), 2,
            "٣٢ سن: ١٦ فوق و١٦ تحت."
        ),
        Question(
            "جغرافيا", "أكبر محيط في العالم هو…",
            listOf("الأطلنطي", "الهندي", "الهادي", "المتجمد الشمالي"), 2,
            "المحيط الهادي أكبر وأعمق محيط."
        ),
        Question(
            "جغرافيا", "أهرامات الجيزة موجودة في…",
            listOf("السودان", "مصر", "العراق", "المكسيك"), 1,
            "أهرامات الجيزة في مصر، وهرم خوفو أشهرها."
        ),
        Question(
            "جغرافيا", "نهر الأمازون بيجري في قارة…",
            listOf("أفريقيا", "آسيا", "أمريكا الجنوبية", "أوروبا"), 2,
            "الأمازون في أمريكا الجنوبية وبيعدّي على البرازيل وبيرو."
        ),
        Question(
            "رياضيات", "٧ × ٨ = ؟",
            listOf("54", "56", "58", "64"), 1,
            "٧ × ٨ = ٥٦."
        ),
        Question(
            "رياضيات", "مجموع زوايا المثلث = ؟",
            listOf("90 درجة", "180 درجة", "270 درجة", "360 درجة"), 1,
            "مجموع زوايا أي مثلث ١٨٠ درجة."
        ),
        Question(
            "رياضيات", "العدد الأولي هو اللي…",
            listOf("بيتقسم على نفسه و١ بس", "بيتقسم على ٢", "عدد فردي", "عدد زوجي"), 0,
            "زي ٢ و٣ و٥ و٧: مفيش قاسم غير نفسه و١."
        ),
        Question(
            "تقنية", "الملف اللي امتداده .py بيتكتب بأنهي لغة؟",
            listOf("كوتلين", "بايثون", "جافاسكريبت", "سويفت"), 1,
            "py اختصار Python."
        ),
        Question(
            "تقنية", "في البرمجة، المتغير اللي قيمته مبتتغيرش اسمه…",
            listOf("var", "const", "loop", "array"), 1,
            "const في كوتلين والـJS معناها قيمة ثابتة."
        ),
        Question(
            "تاريخ", "الحرب العالمية التانية خلصت سنة…",
            listOf("1918", "1939", "1945", "1950"), 2,
            "خلصت ١٩٤٥، والأولى خلصت ١٩١٨."
        ),
        Question(
            "تاريخ", "أول مهمة وصّلت إنسان لسطح القمر كانت…",
            listOf("أبولو 11", "أبولو 13", "سبوتنيك 1", "فوياجر 1"), 0,
            "أبولو ١١ سنة ١٩٦٩."
        ),
        Question(
            "رياضة", "كام لاعب في فريق كرة القدم على الملعب؟",
            listOf("9", "10", "11", "12"), 2,
            "١١ لاعب لكل فريق، غير البدلاء."
        ),
        Question(
            "رياضة", "كام لاعب في فريق الكرة الطائرة على الملعب؟",
            listOf("5", "6", "7", "8"), 1,
            "٦ لاعبين لكل فريق."
        )
    )
}

private val Ink = Color(0xFFF5F5FA)
private val Dim = Color(0xFF9C9CB0)
private val CardBg = Color(0xFF171722)
private val Good = Color(0xFF2FBF71)
private val Bad = Color(0xFFE8564A)
private val Ember = Color(0xFFFF6A3D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(primary = Ember, background = Color(0xFF0B0B0F))) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    QuizApp()
                }
            }
        }
    }
}

@Composable
fun QuizApp() {
    var round by remember { mutableStateOf(0) }
    val deck = remember(round) { QuizData.questions.shuffled(Random(round * 977 + 13)) }
    var index by remember(round) { mutableStateOf(0) }
    var score by remember(round) { mutableStateOf(0) }
    var picked by remember(round) { mutableStateOf(-1) }
    var finished by remember(round) { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0B0B0F)) {
        if (finished) {
            ResultScreen(
                score = score,
                total = deck.size,
                onRetry = { round++ }
            )
        } else {
            val q = deck[index]
            QuestionScreen(
                q = q,
                number = index + 1,
                total = deck.size,
                score = score,
                picked = picked,
                onPick = { choice ->
                    if (picked == -1) {
                        picked = choice
                        if (choice == q.correct) score++
                    }
                },
                onNext = {
                    if (index + 1 >= deck.size) finished = true
                    else { index++; picked = -1 }
                }
            )
        }
    }
}

@Composable
fun QuestionScreen(
    q: Question,
    number: Int,
    total: Int,
    score: Int,
    picked: Int,
    onPick: (Int) -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Text("أسئلة متنوعة", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(4.dp))
        Text("سؤال $number من $total · النتيجة $score", fontSize = 12.sp, color = Dim)

        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { number.toFloat() / total.toFloat() },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = Ember,
            trackColor = Color(0xFF23232F)
        )

        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF2A1712), RoundedCornerShape(99.dp))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Text(q.category, fontSize = 12.sp, color = Color(0xFFFFC3A8), fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(12.dp))
        Text(q.text, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink, lineHeight = 30.sp)

        Spacer(Modifier.height(16.dp))
        q.choices.forEachIndexed { i, choice ->
            ChoiceRow(
                label = choice,
                state = when {
                    picked == -1 -> 0
                    i == q.correct -> 1
                    i == picked -> 2
                    else -> 0
                },
                enabled = picked == -1,
                onTap = { onPick(i) }
            )
            Spacer(Modifier.height(10.dp))
        }

        if (picked != -1) {
            val right = picked == q.correct
            Card(
                colors = CardDefaults.cardColors(containerColor = if (right) Color(0xFF102A1C) else Color(0xFF2A1212)),
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text(
                        if (right) "صح ✓" else "غلط ✗",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = if (right) Good else Bad
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        if (right) q.why else "الإجابة الصح: ${q.choices[q.correct]}. ${q.why}",
                        fontSize = 13.sp,
                        color = Ink,
                        lineHeight = 21.sp
                    )
                }
            }

            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onNext,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Ember),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    if (number >= total) "شوف النتيجة" else "السؤال اللي بعده",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF14070A)
                )
            }
        }
    }
}

@Composable
fun ChoiceRow(label: String, state: Int, enabled: Boolean, onTap: () -> Unit) {
    val bg = when (state) {
        1 -> Color(0xFF102A1C)
        2 -> Color(0xFF2A1212)
        else -> CardBg
    }
    val border = when (state) {
        1 -> Good
        2 -> Bad
        else -> Color(0xFF2A2A38)
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .background(bg, RoundedCornerShape(14.dp))
            .border(1.dp, border, RoundedCornerShape(14.dp))
            .clickable(enabled = enabled) { onTap() }
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(label, fontSize = 16.sp, color = Ink, textAlign = TextAlign.Start)
    }
}

@Composable
fun ResultScreen(score: Int, total: Int, onRetry: () -> Unit) {
    val percent = (score * 100) / total
    val message = when {
        percent >= 90 -> "ممتاز! تقريبًا كل حاجة صح."
        percent >= 70 -> "كويس جدًا — فوق المتوسط."
        percent >= 50 -> "نص ونص، محتاج مراجعة بسيطة."
        else -> "يلا نجرب تاني، الأسئلة بتتكرر بشكل مختلف."
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF151021), Color(0xFF0B0B0F))))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("خلصت الأسئلة", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(20.dp))
        Text("$score / $total", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = Ember)
        Spacer(Modifier.height(6.dp))
        Text("$percent%", fontSize = 18.sp, color = Ink)
        Spacer(Modifier.height(14.dp))
        Text(message, fontSize = 14.sp, color = Dim, textAlign = TextAlign.Center)
        Spacer(Modifier.height(26.dp))
        Button(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Ember),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("جرّب تاني", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF14070A))
        }
    }
}
