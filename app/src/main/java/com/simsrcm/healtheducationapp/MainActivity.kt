package com.simsrcm.healtheducationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.pow
import kotlin.math.roundToInt

enum class ToolCategory {
    RISK,
    SUPPORT,
    EDUCATIONAL,
    RESOURCE
}

data class HealthTool(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val category: ToolCategory = ToolCategory.SUPPORT,
    val subtitle: String? = null
)

val riskAssessmentTools = listOf(
    HealthTool("CVD Risk Assessment", Icons.Filled.Favorite, "cvd_risk", ToolCategory.RISK, "10-year ASCVD prediction"),
    HealthTool("Diabetes Risk", Icons.Filled.LocalHospital, "diabetes_risk", ToolCategory.RISK, "FINDRISC-inspired score"),
    HealthTool("Hypertension Risk", Icons.Filled.MedicalServices, "hypertension_risk", ToolCategory.RISK, "BP & lifestyle screen"),
    HealthTool("High-Risk Pregnancy", Icons.Filled.ChildCare, "pregnancy_risk", ToolCategory.RISK, "Pre-eclampsia focus"),
    HealthTool("Fall Risk Assessment", Icons.Filled.Accessibility, "fall_risk", ToolCategory.RISK, "Geriatric safety check"),
    HealthTool("Osteoporosis Risk", Icons.Filled.Bloodtype, "osteoporosis_risk", ToolCategory.RISK, "FRAX-style guidance"),
    HealthTool("Kidney Disease Risk", Icons.Filled.Biotech, "kidney_risk", ToolCategory.RISK, "CKD risk panel"),
    HealthTool("Thyroid Assessment", Icons.Filled.Science, "thyroid_assessment", ToolCategory.RISK, "Symptom + risk scoring"),
    HealthTool("Stroke Risk (CHA₂DS₂-VASc)", Icons.Filled.Shield, "stroke_risk", ToolCategory.RISK, "Atrial fibrillation stroke"),
    HealthTool("PE Risk (Revised Wells)", Icons.Filled.DirectionsRun, "pe_risk", ToolCategory.RISK, "Pulmonary embolism score"),
    HealthTool("Sepsis qSOFA", Icons.Filled.Warning, "sepsis_qsofa", ToolCategory.RISK, "Rapid sepsis screening"),
    HealthTool("Malnutrition Risk (MNA)", Icons.Filled.Restaurant, "malnutrition_risk", ToolCategory.RISK, "Nutrition for older adults"),
    HealthTool("TB Symptom Screening", Icons.Filled.LocalPharmacy, "tb_screening", ToolCategory.RISK, "TB triage checklist")
)

val supportingTools = listOf(
    HealthTool("IEC Poster Generator", Icons.Filled.Create, "iec_generator"),
    HealthTool("Mental Health", Icons.Filled.Home, "mental_health"),
    HealthTool("Cancer Screening", Icons.Filled.Build, "cancer_screening"),
    HealthTool("Health Calculators", Icons.Filled.Home, "calculators"),
    HealthTool("Pediatric Growth", Icons.Filled.Home, "pediatric_growth"),
    HealthTool("Geriatric Frailty", Icons.Filled.Home, "geriatric_frailty"),
    HealthTool("Vision Screening", Icons.Filled.Home, "vision_screening"),
    HealthTool("Hearing Screening", Icons.Filled.Home, "hearing_screening"),
    HealthTool("Sleep Quality", Icons.Filled.Home, "sleep_quality"),
    HealthTool("Nutritional Assessment", Icons.Filled.Home, "nutrition_assessment"),
    HealthTool("Cognitive Assessment", Icons.Filled.Home, "cognitive_assessment"),
    HealthTool("Substance Use Screening", Icons.Filled.Home, "substance_screening"),
    HealthTool("Postnatal Depression", Icons.Filled.Home, "postnatal_depression"),
    HealthTool("COPD Assessment", Icons.Filled.Home, "copd_assessment"),
    HealthTool("Asthma Control", Icons.Filled.Home, "asthma_control"),
    HealthTool("Beck Anxiety", Icons.Filled.Home, "beck_anxiety"),
    HealthTool("CES-D Depression", Icons.Filled.Home, "ces_depression"),
    HealthTool("Pain Assessment", Icons.Filled.Home, "pain_assessment"),
    HealthTool("Functional Assessment", Icons.Filled.Home, "functional_assessment"),
    HealthTool("Quality of Life", Icons.Filled.Home, "quality_of_life"),
    HealthTool("Emergency Guidelines", Icons.Filled.Home, "emergency_guidelines"),
    HealthTool("Vaccination Schedule", Icons.Filled.Home, "vaccination_schedule"),
    HealthTool("Advice Summary", Icons.Filled.Home, "advice_summary"),
    HealthTool("Counselling Chat", Icons.Filled.Home, "counselling_chat"),
    HealthTool("Health Resources", Icons.Filled.Info, "resources"),
    HealthTool("Anthropometry Risk", Icons.Filled.FitnessCenter, "anthropometry_risk"),
    HealthTool("AUDIT Alcohol Screening", Icons.Filled.LocalBar, "audit_screening"),
    HealthTool("PHQ-9 Depression Screening", Icons.Filled.SentimentDissatisfied, "phq9_screening"),
    HealthTool("About", Icons.Filled.Person, "about")
)

private val auditQuestions = listOf(
    "How often do you have a drink containing alcohol?",
    "How many drinks containing alcohol do you have on a typical day when you are drinking?",
    "How often do you have six or more drinks on one occasion?",
    "How often during the last year have you found that you were not able to stop drinking once you had started?",
    "How often during the last year have you failed to do what was normally expected because of drinking?",
    "How often during the last year have you needed a first drink in the morning to get yourself going after a heavy drinking session?",
    "How often during the last year have you had a feeling of guilt or remorse after drinking?",
    "How often during the last year have you been unable to remember what happened the night before because you had been drinking?",
    "Have you or someone else been injured as a result of your drinking?",
    "Has a relative or friend, doctor, or other health worker been concerned about your drinking or suggested you cut down?"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HealthEducationApp()
        }
    }
}

@Composable
fun HealthEducationApp() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(navController = navController, startDestination = "home") {
            composable("home") { HomeScreen(navController) }
            composable("iec_generator") { IECGeneratorScreen(navController) }
            composable("cvd_risk") { CVDRiskScreen(navController) }
            composable("diabetes_risk") { DiabetesRiskScreen(navController) }
            composable("hypertension_risk") { HypertensionRiskScreen(navController) }
            composable("mental_health") { MentalHealthScreen(navController) }
            composable("cancer_screening") { CancerScreeningScreen(navController) }
            composable("calculators") { CalculatorsScreen(navController) }
            composable("pediatric_growth") { PediatricGrowthScreen(navController) }
            composable("geriatric_frailty") { GeriatricFrailtyScreen(navController) }
            composable("vision_screening") { VisionScreeningScreen(navController) }
            composable("hearing_screening") { HearingScreeningScreen(navController) }
            composable("sleep_quality") { SleepQualityScreen(navController) }
            composable("pregnancy_risk") { PregnancyRiskScreen(navController) }
            composable("nutrition_assessment") { NutritionAssessmentScreen(navController) }
            composable("cognitive_assessment") { CognitiveAssessmentScreen(navController) }
            composable("fall_risk") { FallRiskScreen(navController) }
            composable("substance_screening") { SubstanceScreeningScreen(navController) }
            composable("postnatal_depression") { PostnatalDepressionScreen(navController) }
            composable("copd_assessment") { COPDAssessmentScreen(navController) }
            composable("asthma_control") { AsthmaControlScreen(navController) }
            composable("osteoporosis_risk") { OsteoporosisRiskScreen(navController) }
            composable("kidney_risk") { KidneyRiskScreen(navController) }
            composable("stroke_risk") { StrokeRiskScreen(navController) }
            composable("pe_risk") { PEAssessmentScreen(navController) }
            composable("sepsis_qsofa") { SepsisScreen(navController) }
            composable("malnutrition_risk") { MalnutritionRiskScreen(navController) }
            composable("tb_screening") { TBScreeningScreen(navController) }
            composable("thyroid_assessment") { ThyroidAssessmentScreen(navController) }
            composable("anthropometry_risk") { AnthropometryRiskScreen(navController) }
            composable("audit_screening") { AUDITScreen(navController) }
            composable("phq9_screening") { PHQ9AssessmentScreen(navController) }
            composable("beck_anxiety") { BeckAnxietyScreen(navController) }
            composable("ces_depression") { CESDepressionScreen(navController) }
            composable("pain_assessment") { PainAssessmentScreen(navController) }
            composable("functional_assessment") { FunctionalAssessmentScreen(navController) }
            composable("quality_of_life") { QualityOfLifeScreen(navController) }
            composable("emergency_guidelines") { EmergencyGuidelinesScreen(navController) }
            composable("vaccination_schedule") { VaccinationScheduleScreen(navController) }
            composable("advice_summary") { AdviceSummaryScreen(navController) }
            composable("counselling_chat") { CounsellingChatScreen(navController) }
            composable("resources") { ResourcesScreen(navController) }
            composable("about") { AboutScreen(navController) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = { HomeTopBar() },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Text(
                    text = "Professional health assessment tools for MBBS/MD students and practitioners.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Start
                )
            }

            item {
                SectionHeader(
                    title = "Risk Assessment Toolkit",
                    subtitle = "Clinical scales ready for bedside & ward rounds.",
                    icon = Icons.Filled.HealthAndSafety
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 180.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 360.dp, max = 520.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(riskAssessmentTools) { tool ->
                        RiskToolCard(
                            tool = tool,
                            modifier = Modifier
                                .height(200.dp),
                            onSelect = { navController.navigate(tool.route) }
                        )
                    }
                }
            }

            item {
                SectionHeader(
                    title = "All Tools & Resources",
                    subtitle = "Evidence-backed modules covering prevention, screening and counseling.",
                    icon = Icons.Filled.MenuBook
                )
            }

            item {
                FlowRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    supportingTools.forEach { tool ->
                        UtilityToolCard(
                            tool = tool,
                            onSelect = { navController.navigate(tool.route) },
                            modifier = Modifier
                                .width(160.dp)
                                .height(150.dp)
                                .padding(end = 12.dp, bottom = 12.dp)
                        )
                    }
                }
            }

            item {
                AuthorAttributionCard()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeTopBar() {
    CenterAlignedTopAppBar(
        title = {
            Column {
                Text("Health Education App", style = MaterialTheme.typography.titleLarge)
                Text(
                    "Evidence-based & curated for community medicine practice",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
private fun SectionHeader(title: String, subtitle: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)))
        }
    }
}

@Composable
private fun RiskToolCard(tool: HealthTool, modifier: Modifier = Modifier, onSelect: () -> Unit) {
    Card(
        onClick = onSelect,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = tool.icon,
                contentDescription = tool.title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Text(tool.title, style = MaterialTheme.typography.titleMedium)
            tool.subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Tap to open", style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun UtilityToolCard(tool: HealthTool, onSelect: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onSelect,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(
                imageVector = tool.icon,
                contentDescription = tool.title,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Text(tool.title, style = MaterialTheme.typography.titleSmall)
        }
    }
}

@Composable
private fun AuthorAttributionCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Author & Mentor",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "Dr Siddalingaiah H S",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "Professor, Community Medicine, SIMSRH, Tumkur",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "hssling@yahoo.com • 8941087719",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun IECGeneratorScreen(navController: androidx.navigation.NavController) {
    var selectedTopic by remember { mutableStateOf("Hypertension") }
    var generatedPoster by remember { mutableStateOf("") }

    val topics = listOf("Hypertension", "Diabetes", "Cardiovascular Health", "Mental Health", "Nutrition", "Vaccination")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = "IEC Poster Generator",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Select Health Topic:", style = MaterialTheme.typography.titleMedium)
        topics.forEach { topic ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedTopic == topic,
                    onClick = { selectedTopic = topic }
                )
                Text(topic, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                generatedPoster = generateIECContent(selectedTopic)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Generate Poster Content")
        }

        if (generatedPoster.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Generated IEC Poster Content:",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = generatedPoster,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

fun generateIECContent(topic: String): String {
    val content = when (topic) {
        "Hypertension" -> """
            HIGH BLOOD PRESSURE (HYPERTENSION)

            What is Hypertension?
            High blood pressure is when the force of blood against your artery walls is too high.

            Why is it dangerous?
            • Can lead to heart disease, stroke, kidney failure
            • Often called "silent killer" - no symptoms
            • Affects millions worldwide

            Prevention & Control:
            • Reduce salt intake (<5g/day)
            • Maintain healthy weight
            • Regular exercise (150 min/week)
            • Limit alcohol consumption
            • Regular blood pressure check

            Know your numbers:
            Normal: <120/80 mmHg
            Elevated: 120-129/<80 mmHg
            Stage 1: 130-139/80-89 mmHg
            Stage 2: ≥140/≥90 mmHg

            Consult your doctor regularly!
        """.trimIndent()

        "Diabetes" -> """
            DIABETES AWARENESS

            What is Diabetes?
            Diabetes is a condition where blood sugar levels are too high.

            Types:
            • Type 1: Body doesn't produce insulin
            • Type 2: Body doesn't use insulin properly
            • Gestational: During pregnancy

            Warning Signs:
            • Frequent urination
            • Increased thirst
            • Extreme hunger
            • Unexplained weight loss
            • Fatigue
            • Slow-healing sores

            Prevention:
            • Maintain healthy weight
            • Regular physical activity
            • Balanced diet
            • Regular health check-ups
            • Avoid sugary drinks

            Early detection saves lives!
        """.trimIndent()

        "Cardiovascular Health" -> """
            HEART HEALTH MATTERS

            Cardiovascular diseases are the #1 cause of death globally.

            Risk Factors:
            • High blood pressure
            • High cholesterol
            • Smoking
            • Diabetes
            • Obesity
            • Physical inactivity
            • Unhealthy diet
            • Stress

            Heart-Healthy Lifestyle:
            • Don't smoke
            • Exercise regularly
            • Eat healthy foods
            • Maintain healthy weight
            • Control blood pressure
            • Manage stress
            • Regular check-ups

            Your heart works 24/7 - take care of it!
        """.trimIndent()

        "Mental Health" -> """
            MENTAL HEALTH IS IMPORTANT

            Mental health affects how we think, feel, and act.

            Common Issues:
            • Depression
            • Anxiety
            • Stress
            • Sleep problems

            Signs to Watch:
            • Persistent sadness
            • Loss of interest
            • Changes in sleep/appetite
            • Difficulty concentrating
            • Feeling worthless

            What You Can Do:
            • Talk to someone you trust
            • Stay physically active
            • Eat healthy foods
            • Get enough sleep
            • Practice relaxation
            • Seek professional help

            You are not alone - help is available!
        """.trimIndent()

        "Nutrition" -> """
            EAT RIGHT, LIVE HEALTHY

            Nutrition is key to good health and disease prevention.

            Daily Recommendations:
            • 5 servings of fruits & vegetables
            • Whole grains instead of refined
            • Lean proteins
            • Healthy fats (nuts, olive oil)
            • Limit processed foods & sugars

            Benefits:
            • Strong immune system
            • Healthy weight maintenance
            • Reduced disease risk
            • Better energy levels
            • Improved mental health

            Remember:
            • Eat in moderation
            • Stay hydrated
            • Read food labels
            • Cook at home when possible

            Good nutrition = Good health!
        """.trimIndent()

        "Vaccination" -> """
            VACCINATION PROTECTS YOU

            Vaccines are safe and effective way to prevent diseases.

            Why vaccinate?
            • Protects against serious diseases
            • Prevents outbreaks
            • Protects vulnerable people
            • Saves lives

            National Immunization Schedule:
            • BCG (Birth)
            • Hepatitis B (Birth)
            • OPV/IPV (Birth, 6, 10, 14 weeks)
            • DPT (6, 10, 14 weeks)
            • Measles (9-12 months)
            • MMR (15-18 months)
            • Typhoid (2 years)

            Vaccines work - get vaccinated today!
        """.trimIndent()

        else -> "Select a topic above to generate a community-oriented poster with prevention tips and action steps."
    }

    return content
}

@Composable
fun CancerScreeningScreen(navController: NavController) {
    val screeningPlan = listOf(
        "Breast cancer screening" to listOf(
            "Breast awareness monthly from age 20, with prompt reporting of lumps or skin changes.",
            "Clinical breast exam every 2-3 years for women 25-39 and annually from 40 onwards.",
            "Annual mammography for women 40-74 and early imaging for high-risk individuals."
        ),
        "Cervical cancer screening" to listOf(
            "Pap smear (or high-risk HPV testing) every three years for women 30-65.",
            "Immediate colposcopy referral for any high-grade cytology finding.",
            "HPV vaccination before sexual debut and during adolescence reduces lifetime risk."
        ),
        "Oral cancer screening" to listOf(
            "Inspect oral mucosa in every tobacco or alcohol user during general visits.",
            "Educate about self-checks for non-healing ulcers ≥2 weeks and refer early.",
            "Offer tobacco cessation counseling with every screening."
        ),
        "Colorectal cancer screening" to listOf(
            "Annual fecal immunochemical test (FIT/FOBT) starting at 45 years for average risk.",
            "Colonoscopy every 10 years (or sooner) for those with positive stool tests or family history.",
            "Promote high-fiber diet, limit red meat, and maintain physical activity."
        ),
        "Lung cancer screening (high-risk)" to listOf(
            "Annual low-dose CT scan for individuals 55-80 with ≥30 pack-year tobacco history and recent quit (<15 years).",
            "Support smoking cessation and monitor persistent respiratory symptoms."
        )
    )

    ToolScaffold(
        title = "Cancer Screening Guidelines",
        navController = navController,
        subtitle = "Priority screening pathways meant for public health rounds."
    ) {
        screeningPlan.forEach { (type, bullets) ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(type, style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    BulletList(bullets)
                }
            }
        }
    }
}

@Composable
fun CalculatorsScreen(navController: NavController) {
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var systolic by remember { mutableStateOf("") }
    var diastolic by remember { mutableStateOf("") }
    var sex by remember { mutableStateOf("Male") }

    val heightVal = height.toDoubleOrNull()
    val weightVal = weight.toDoubleOrNull()
    val ageVal = age.toDoubleOrNull()
    val systolicVal = systolic.toDoubleOrNull()
    val diastolicVal = diastolic.toDoubleOrNull()

    val bmi = if (heightVal != null && heightVal > 0 && weightVal != null) {
        weightVal / (heightVal / 100).pow(2)
    } else null
    val bmiCategory = when {
        bmi == null -> "Awaiting height and weight."
        bmi < 18.5 -> "Underweight"
        bmi < 25 -> "Normal"
        bmi < 30 -> "Overweight"
        else -> "Obese"
    }

    val map = if (systolicVal != null && diastolicVal != null) {
        (systolicVal + 2 * diastolicVal) / 3
    } else null

    val bsa = if (heightVal != null && weightVal != null) {
        0.007184 * weightVal.pow(0.425) * heightVal.pow(0.725)
    } else null

    val bmr = if (heightVal != null && weightVal != null && ageVal != null) {
        if (sex == "Male") {
            10 * weightVal + 6.25 * heightVal - 5 * ageVal + 5
        } else {
            10 * weightVal + 6.25 * heightVal - 5 * ageVal - 161
        }
    } else null

    ToolScaffold(
        title = "Clinical Calculators",
        navController = navController,
        subtitle = "Quick formulas for BMI, BSA, BMR and mean arterial pressure."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (cm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Weight (kg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Age (years)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = sex == "Male", onClick = { sex = "Male" })
                        Text("Male")
                        Spacer(modifier = Modifier.width(16.dp))
                        RadioButton(selected = sex == "Female", onClick = { sex = "Female" })
                        Text("Female")
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = systolic,
                    onValueChange = { systolic = it },
                    label = { Text("Systolic BP") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = diastolic,
                    onValueChange = { diastolic = it },
                    label = { Text("Diastolic BP") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Results", style = MaterialTheme.typography.titleLarge)
                    Text("BMI: ${bmi?.let { String.format("%.1f", it) } ?: "--"} ($bmiCategory)")
                    Text("Mean Arterial Pressure: ${map?.let { String.format("%.1f", it) } ?: "--"} mmHg")
                    Text("Body surface area: ${bsa?.let { String.format("%.2f", it) } ?: "--"} m²")
                    Text("Basal metabolic rate: ${bmr?.let { String.format("%.0f", it) } ?: "--"} kcal/day")
                }
            }
        }
    }
}

@Composable
fun PediatricGrowthScreen(navController: NavController) {
    var age by remember { mutableStateOf("") }
    var sex by remember { mutableStateOf("Boy") }
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }

    val ageVal = age.toDoubleOrNull()
    val heightVal = height.toDoubleOrNull()
    val weightVal = weight.toDoubleOrNull()
    val bmi = if (heightVal != null && heightVal > 0 && weightVal != null) {
        weightVal / (heightVal / 100).pow(2)
    } else null

    val recommendedRange = when {
        ageVal == null -> "Enter age to see WHO BMI envelope."
        ageVal < 2 -> "WHO 0-2 years: BMI ~13-18"
        ageVal < 5 -> "WHO 2-5 years: BMI ~14-17"
        ageVal < 10 -> "WHO 5-10 years: BMI ~13-19"
        ageVal < 15 -> "WHO 10-15 years: BMI ~14-21"
        ageVal <= 18 -> "WHO adolescent range: BMI ~16-22"
        else -> "Switch to adult BMI targets after 18 years."
    }

    val interpretation = when {
        bmi == null -> "BMI will appear once height and weight are provided."
        bmi < 14 -> "Possible undernutrition; assess dietary intake and illness."
        bmi < 17 -> "At risk for undernutrition; reinforce healthy feeding."
        bmi < 21 -> "Within expected range for age. Monitor growth trajectory."
        bmi < 25 -> "Watch for early overweight; promote physical activity."
        else -> "Overweight / obese; counsel on balanced nutrition and limit screen time."
    }

    ToolScaffold(
        title = "Pediatric Growth Tracker",
        navController = navController,
        subtitle = "BMI-based cues linked to WHO reference values."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Age (years)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Box(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = sex == "Boy", onClick = { sex = "Boy" })
                        Text("Boy", modifier = Modifier.padding(end = 8.dp))
                        RadioButton(selected = sex == "Girl", onClick = { sex = "Girl" })
                        Text("Girl")
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (cm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Weight (kg)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("BMI: ${bmi?.let { "%.1f".format(it) } ?: "--"}", style = MaterialTheme.typography.titleLarge)
                    Text("Interpretation: $interpretation")
                    Text("Recommended BMI envelope: $recommendedRange", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun GeriatricFrailtyScreen(navController: NavController) {
    val domains = listOf(
        "Fatigue most of the time",
        "Resistance: cannot climb one flight",
        "Ambulation: difficulty walking several blocks",
        "Illness burden ≥5 chronic conditions",
        "Weight loss ≥5% in last 6 months"
    )
    val selections = remember { mutableStateListOf(*Array(domains.size) { false }) }
    val score = selections.count { it }
    val interpretation = when {
        score >= 3 -> "Frail: comprehensive geriatric assessment indicated."
        score >= 1 -> "Prefrail: monitor and strengthen mobility."
        else -> "Robust: encourage continued activity and nutrition."
    }

    ToolScaffold(
        title = "Geriatric Frailty Screener",
        navController = navController,
        subtitle = "FRAIL checklist for older adults during community visits."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            domains.forEachIndexed { index, domain ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = selections[index], onCheckedChange = { selections[index] = it })
                    Text(domain, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("FRAIL score: $score / ${domains.size}", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun VisionScreeningScreen(navController: NavController) {
    var rightEye by remember { mutableStateOf("6/6") }
    var leftEye by remember { mutableStateOf("6/6") }
    val symptoms = listOf(
        "Blurry or double vision",
        "Eye pain or redness",
        "Frequent headaches",
        "Difficulty reading",
        "Recent change in glasses"
    )
    val symptomSelection = remember { mutableStateListOf(*Array(symptoms.size) { false }) }

    fun decimalAcuity(value: String): Double? {
        val parts = value.split("/").mapNotNull { it.trim().toDoubleOrNull() }
        return if (parts.size == 2 && parts[1] != 0.0) {
            parts[0] / parts[1]
        } else null
    }

    val acuities = listOf(decimalAcuity(rightEye), decimalAcuity(leftEye))
    val minAcuity = acuities.filterNotNull().minOrNull()
    val referralNeeded = minAcuity != null && minAcuity < 1.0 || symptomSelection.count { it } >= 2
    val interpretation = if (referralNeeded) {
        "Refer to ophthalmology for comprehensive exam and refraction."
    } else {
        "Vision is within acceptable limits; routine screening at next visit."
    }

    ToolScaffold(
        title = "Vision Screening",
        navController = navController,
        subtitle = "Simple acuity check and symptom screen."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = rightEye,
                    onValueChange = { rightEye = it },
                    label = { Text("Right eye (e.g., 6/6)") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = leftEye,
                    onValueChange = { leftEye = it },
                    label = { Text("Left eye (e.g., 6/6)") },
                    modifier = Modifier.weight(1f)
                )
            }
            Text("Select symptoms observed:", style = MaterialTheme.typography.bodyMedium)
            symptoms.forEachIndexed { index, item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = symptomSelection[index], onCheckedChange = { symptomSelection[index] = it })
                    Text(item, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Minimum acuity observed: ${minAcuity?.let { "${"%.2f".format(it)}" } ?: "--"}")
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun HearingScreeningScreen(navController: NavController) {
    val questions = listOf(
        "Difficulty following conversations in noisy rooms",
        "Family says you turn up the volume frequently",
        "Ringing or buzzing in the ears",
        "Missing sounds while watching TV or lectures",
        "Need to ask people to repeat instructions"
    )
    val answers = remember { mutableStateListOf(*Array(questions.size) { 0 }) }
    val options = listOf("Never", "Sometimes", "Often")
    val totalScore = answers.sum()
    val interpretation = when {
        totalScore >= 8 -> "High likelihood of hearing impairment; audiology referral."
        totalScore >= 4 -> "Mild difficulty; consider hearing screening and amplification."
        else -> "Hearing appears satisfactory; continue routine monitoring."
    }

    ToolScaffold(
        title = "Hearing Screening",
        navController = navController,
        subtitle = "Rapid subjective hearing check for clinics."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            questions.forEachIndexed { index, question ->
                ScaleQuestionCard(
                    question = question,
                    options = options,
                    selected = answers[index],
                    onSelect = { answers[index] = it }
                )
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total hearing score: $totalScore", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun SleepQualityScreen(navController: NavController) {
    var duration by remember { mutableStateOf(7f) }
    var latency by remember { mutableStateOf(15f) }
    var disturbances by remember { mutableStateOf(1f) }
    var daytime by remember { mutableStateOf(1f) }
    var sleepStatus by remember { mutableStateOf("") }
    var sleepScore by remember { mutableStateOf(0) }

    ToolScaffold(
        title = "Sleep Quality Assessment",
        navController = navController,
        subtitle = "Simple PSQI-inspired scoring for clinical use."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Hours of sleep per night: ${"%.1f".format(duration)}")
            Slider(
                value = duration,
                onValueChange = { duration = it },
                valueRange = 4f..10f,
                steps = 5
            )
            Text("Sleep latency (minutes): ${latency.toInt()}")
            Slider(
                value = latency,
                onValueChange = { latency = it },
                valueRange = 0f..60f,
                steps = 5
            )
            Text("Nighttime disturbances score: ${disturbances.toInt()} (0=no issues; 5=every night)")
            Slider(value = disturbances, onValueChange = { disturbances = it }, valueRange = 0f..5f, steps = 5)
            Text("Daytime dysfunction frequency: ${daytime.toInt()} (0=never; 3=every day)")
            Slider(value = daytime, onValueChange = { daytime = it }, valueRange = 0f..3f, steps = 3)
            Button(
                onClick = {
                    val durationScore = when {
                        duration in 7f..9f -> 0
                        duration < 6f -> 2
                        else -> 1
                    }
                    val latencyScore = when {
                        latency <= 15f -> 0
                        latency <= 30f -> 1
                        latency <= 45f -> 2
                        else -> 3
                    }
                    val disturbanceScore = disturbances.toInt().coerceIn(0, 5)
                    val daytimeScore = daytime.toInt().coerceIn(0, 3)
                    sleepScore = durationScore + latencyScore + disturbanceScore + daytimeScore
                    sleepStatus = when {
                        sleepScore <= 3 -> "Good sleep quality"
                        sleepScore <= 7 -> "Fair; some hygiene changes advised"
                        sleepScore <= 10 -> "Poor; consider sleep hygiene and diary"
                        else -> "Very poor; consider specialist referral"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Sleep Score")
            }
            if (sleepStatus.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Sleep score: $sleepScore", style = MaterialTheme.typography.headlineSmall)
                        Text(sleepStatus, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun NutritionAssessmentScreen(navController: NavController) {
    var fruits by remember { mutableStateOf(3f) }
    var vegetables by remember { mutableStateOf(3f) }
    var proteins by remember { mutableStateOf(2f) }
    var processed by remember { mutableStateOf(1f) }
    var hydration by remember { mutableStateOf(2f) }

    val positiveScore = (fruits + vegetables + proteins + hydration)
    val totalScore = ((positiveScore * 2) - processed).toInt().coerceAtLeast(0)
    val interpretation = when {
        totalScore >= 15 -> "Well-balanced intake; reinforce current patterns."
        totalScore >= 10 -> "Adequate diet; encourage more variety."
        totalScore >= 5 -> "Suboptimal; focus on increasing produce and hydration."
        else -> "Poor diet; urgent dietary counseling and meal planning."
    }

    ToolScaffold(
        title = "Nutrition Assessment",
        navController = navController,
        subtitle = "Frequency sliders reflect servings per day."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            listOf(
                "Daily fruit servings" to fruits,
                "Daily vegetable servings" to vegetables,
                "Protein servings" to proteins,
                "Processed / fried meals" to processed,
                "Hydration (glasses)" to hydration
            ).forEach { (label, value) ->
                Column {
                    Text("$label: ${value.toInt()}")
                    Slider(
                        value = value,
                        onValueChange = { v ->
                            when (label) {
                                "Daily fruit servings" -> fruits = v
                                "Daily vegetable servings" -> vegetables = v
                                "Protein servings" -> proteins = v
                                "Processed / fried meals" -> processed = v
                                "Hydration (glasses)" -> hydration = v
                            }
                        },
                        valueRange = 0f..5f,
                        steps = 5
                    )
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Nutrition score: $totalScore/20", style = MaterialTheme.typography.headlineSmall)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                    Text("Lower processed intake and higher hydration improve the score.")
                }
            }
        }
    }
}

@Composable
fun SubstanceScreeningScreen(navController: NavController) {
    val questions = listOf(
        "Tobacco or nicotine use",
        "Alcohol (more than occasional)",
        "Non-prescribed substance or medication use"
    )
    val answers = remember { mutableStateListOf(*Array(questions.size) { 0 }) }
    val optionLabels = listOf(
        "Never",
        "Occasional",
        "Several times a week",
        "Daily"
    )
    val totalScore = answers.sum()
    val interpretation = when {
        totalScore >= 6 -> "High-risk use; brief intervention and referral indicated."
        totalScore >= 3 -> "Moderate concern; counsel on harm reduction."
        else -> "Low risk; continue routine prevention."
    }

    ToolScaffold(
        title = "Substance Use Screening",
        navController = navController,
        subtitle = "Quick triage for tobacco, alcohol, and other substances."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            questions.forEachIndexed { index, question ->
                ScaleQuestionCard(
                    question = question,
                    options = optionLabels,
                    selected = answers[index],
                    onSelect = { answers[index] = it }
                )
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Aggregate substance score: $totalScore", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun PostnatalDepressionScreen(navController: NavController) {
    data class EPDSItem(val prompt: String, val options: List<String>, val reverse: Boolean = false)

    val items = listOf(
        EPDSItem(
            "I have been able to laugh and see the funny side of things",
            listOf("As much as I always could", "Not quite so much now", "Definitely not so much now", "Not at all"),
            reverse = true
        ),
        EPDSItem(
            "I have looked forward with enjoyment to things",
            listOf("As much as I always could", "Not quite so much now", "Definitely not so much now", "Not at all"),
            reverse = true
        ),
        EPDSItem("I have blamed myself unnecessarily when things went wrong", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("I have been anxious or worried for no good reason", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("I have felt scared or panicky for no very good reason", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("Things have been getting on top of me", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("I have been so unhappy that I have had difficulty sleeping", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("I have felt sad or miserable", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("I have been so unhappy that I have been crying", listOf("Not at all", "Hardly ever", "Sometimes", "Often")),
        EPDSItem("The thought of harming myself has occurred to me", listOf("Never", "Hardly ever", "Sometimes", "Quite often"))
    )

    val answers = remember { mutableStateListOf(*Array(items.size) { 0 }) }
    val calculatedScore = items.mapIndexed { index, item ->
        val base = answers[index]
        if (item.reverse) 3 - base else base
    }.sum()

    val interpretation = when {
        calculatedScore >= 13 -> "Likely postnatal depression; referral to mental health services."
        calculatedScore >= 10 -> "Borderline symptoms; monitor closely and offer support."
        else -> "Low likelihood; continue with supportive counseling."
    }

    ToolScaffold(
        title = "Postnatal Depression (EPDS)",
        navController = navController,
        subtitle = "Scores ≥13 suggest need for specialist evaluation."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items.forEachIndexed { index, item ->
                ScaleQuestionCard(
                    question = item.prompt,
                    options = item.options,
                    selected = answers[index],
                    onSelect = { answers[index] = it }
                )
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("EPDS total score: $calculatedScore", style = MaterialTheme.typography.headlineSmall)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun AdviceSummaryScreen(navController: NavController) {
    var patientName by remember { mutableStateOf("") }
    var chiefConcern by remember { mutableStateOf("") }
    var vitalFocus by remember { mutableStateOf("") }
    var plan by remember { mutableStateOf("") }

    val summary = buildString {
        if (patientName.isNotBlank()) append("Patient: $patientName\n")
        if (chiefConcern.isNotBlank()) append("Concern: $chiefConcern\n")
        if (vitalFocus.isNotBlank()) append("Key focus: $vitalFocus\n")
        if (plan.isNotBlank()) append("Plan: $plan\n")
    }

    ToolScaffold(
        title = "Advice Summary",
        navController = navController,
        subtitle = "Craft a focused referral or follow-up note swiftly."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = patientName,
                onValueChange = { patientName = it },
                label = { Text("Patient name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = chiefConcern,
                onValueChange = { chiefConcern = it },
                label = { Text("Primary concern") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = vitalFocus,
                onValueChange = { vitalFocus = it },
                label = { Text("Vitals / focus area") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = plan,
                onValueChange = { plan = it },
                label = { Text("Recommended plan / follow-up") },
                modifier = Modifier.fillMaxWidth()
            )
            if (summary.isNotBlank()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Summary", style = MaterialTheme.typography.titleLarge)
                        Text(summary.trim(), style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun CounsellingChatScreen(navController: NavController) {
    val patientStatements = listOf(
        "I feel overwhelmed with academic pressure.",
        "Night sweats and anxiety have increased despite rest.",
        "I am unsure how to counsel a patient with chronic stress."
    )
    val tips = listOf(
        "Start with diaphragmatic breathing for two minutes to ground the patient.",
        "Use reflective listening and affirm their resilience.",
        "Set one small, achievable wellness goal for the next 24 hours.",
        "Encourage peer or family support while preserving confidentiality."
    )
    var tipIndex by remember { mutableStateOf(0) }

    ToolScaffold(
        title = "Counselling Chat",
        navController = navController,
        subtitle = "Modelled conversation for supportive communication."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            patientStatements.forEach { statement ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Patient", style = MaterialTheme.typography.labelLarge)
                        Text(statement, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Counsellor", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text(tips[tipIndex], style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { tipIndex = (tipIndex + 1) % tips.size }) {
                        Text("Next supportive tip")
                    }
                }
            }
        }
    }
}

@Composable
fun ResourcesScreen(navController: NavController) {
    data class ResourceLink(val title: String, val detail: String)
    val resources = listOf(
        ResourceLink("WHO Global Health Observatory", "Key datasets for morbidity and mortality (https://www.who.int/data/gho)."),
        ResourceLink("NFHS-5 National Facts", "Latest Indian health indicators for program planning (https://rchiips.org/NFHS)."),
        ResourceLink("ICMR Non-Communicable Disease Toolkit", "Clinical algorithms and community intervention resources."),
        ResourceLink("District Health Information System", "Local service delivery dashboards available through DHIS2 portals.")
    )

    ToolScaffold(
        title = "Resources & References",
        navController = navController,
        subtitle = "Curated portals, guidelines and data sources for practitioners."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            resources.forEach { resource ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(resource.title, style = MaterialTheme.typography.titleMedium)
                        Text(resource.detail, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}


@Composable
fun MentalHealthScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("PHQ-9 Depression", "GAD-7 Anxiety")

    ToolScaffold(
        title = "Mental Health Screening",
        navController = navController,
        subtitle = "Structured PHQ-9 and GAD-7 scoring with interpretation."
    ) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        when (selectedTab) {
            0 -> PHQ9Form()
            else -> GAD7Form()
        }
    }
}

@Composable
private fun PHQ9Form() {
    val questions = listOf(
        "Little interest or pleasure in doing things",
        "Feeling down, depressed, or hopeless",
        "Trouble falling or staying asleep, or sleeping too much",
        "Feeling tired or having little energy",
        "Poor appetite or overeating",
        "Feeling bad about yourself or that you are a failure",
        "Trouble concentrating on things",
        "Moving or speaking so slowly that other people could have noticed",
        "Thoughts that you would be better off dead or of hurting yourself"
    )
    val options = listOf("Not at all", "Several days", "More than half the days", "Nearly every day")
    val answers = remember { mutableStateListOf(*Array(9) { 0 }) }
    var totalScore by remember { mutableStateOf(0) }
    var severity by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        questions.forEachIndexed { index, question ->
            ScaleQuestionCard(
                question = "${index + 1}. $question",
                options = options,
                selected = answers[index],
                onSelect = {
                    answers[index] = it
                    totalScore = answers.sum()
                }
            )
        }
        Button(
            onClick = {
                totalScore = answers.sum()
                severity = when {
                    totalScore >= 20 -> "Severe depression"
                    totalScore >= 15 -> "Moderately severe"
                    totalScore >= 10 -> "Moderate depression"
                    totalScore >= 5 -> "Mild depression"
                    else -> "Minimal depressive symptoms"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate PHQ-9 Score")
        }
        if (totalScore > 0) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Total Score: $totalScore", style = MaterialTheme.typography.titleMedium)
                    Text("Severity: $severity", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun GAD7Form() {
    val questions = listOf(
        "Feeling nervous, anxious, or on edge",
        "Not being able to stop or control worrying",
        "Worrying too much about different things",
        "Trouble relaxing",
        "Being so restless that it's hard to sit still",
        "Becoming easily annoyed or irritable",
        "Feeling afraid as if something awful might happen"
    )
    val options = listOf("Not at all", "Several days", "More than half the days", "Nearly every day")
    val answers = remember { mutableStateListOf(*Array(7) { 0 }) }
    var totalScore by remember { mutableStateOf(0) }
    var severity by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        questions.forEachIndexed { index, question ->
            ScaleQuestionCard(
                question = "${index + 1}. $question",
                options = options,
                selected = answers[index],
                onSelect = {
                    answers[index] = it
                    totalScore = answers.sum()
                }
            )
        }
        Button(
            onClick = {
                totalScore = answers.sum()
                severity = when {
                    totalScore >= 15 -> "Severe anxiety"
                    totalScore >= 10 -> "Moderate anxiety"
                    totalScore >= 5 -> "Mild anxiety"
                    else -> "Minimal anxiety"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate GAD-7 Score")
        }
        if (totalScore > 0) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Total Score: $totalScore", style = MaterialTheme.typography.titleMedium)
                    Text("Severity: $severity", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ScaleQuestionCard(
    question: String,
    options: List<String>,
    selected: Int,
    onSelect: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                question,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth()
            ) {
                options.forEachIndexed { index, option ->
                    FilterChip(
                        selected = selected == index,
                        onClick = { onSelect(index) },
                        label = {
                            Text(
                                option,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2
                            )
                        },
                        modifier = Modifier
                            .padding(end = 8.dp, bottom = 8.dp)
                            .heightIn(min = 36.dp)
                            .defaultMinSize(minWidth = 64.dp)
                    )
                }
            }
        }
    }
}
@Composable
fun BeckAnxietyScreen(navController: NavController) {
    val questions = listOf(
        "Numbness or tingling",
        "Feeling hot",
        "Wobbliness in legs",
        "Unable to relax",
        "Fear of worst happening",
        "Dizzy or lightheaded",
        "Heart pounding or racing",
        "Feeling unsteady",
        "Feeling terrified",
        "Feeling nervous",
        "Feeling of choking",
        "Hands trembling",
        "Feeling shaky or unsteady",
        "Fear of losing control",
        "Difficulty breathing",
        "Fear of dying",
        "Feeling scared",
        "Indigestion or stomach discomfort",
        "Feeling faint or lightheaded",
        "Face flushed",
        "Sweats (hot or cold)"
    )
    val answers = remember { mutableStateListOf(*Array(questions.size) { 0 }) }
    var totalScore by remember { mutableStateOf(0) }
    var severity by remember { mutableStateOf("") }

    ToolScaffold(
        title = "Beck Anxiety Inventory",
        navController = navController,
        subtitle = "Rate intensity of each symptom over the past week."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            questions.forEachIndexed { index, question ->
                ScaleQuestionCard(
                    question = "${index + 1}. $question",
                    options = listOf("Not at all", "Mildly", "Moderately", "Severely"),
                    selected = answers[index],
                    onSelect = {
                        answers[index] = it
                        totalScore = answers.sum()
                    }
                )
            }
            Button(
                onClick = {
                    totalScore = answers.sum()
                    severity = when {
                        totalScore >= 26 -> "Severe anxiety"
                        totalScore >= 16 -> "Moderate anxiety"
                        totalScore >= 8 -> "Mild anxiety"
                        else -> "Minimal anxiety"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate BAI Score")
            }
            if (totalScore > 0) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Total Score: $totalScore", style = MaterialTheme.typography.titleMedium)
                        Text("Severity: $severity", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun CognitiveAssessmentScreen(navController: NavController) {
    var age by remember { mutableStateOf("") }
    var education by remember { mutableStateOf("") }
    var visuoExecutive by remember { mutableStateOf(0) }
    var naming by remember { mutableStateOf(0) }
    var attention by remember { mutableStateOf(0) }
    var language by remember { mutableStateOf(0) }
    var abstraction by remember { mutableStateOf(0) }
    var delayedRecall by remember { mutableStateOf(0) }
    var orientation by remember { mutableStateOf(0) }
    var totalScore by remember { mutableStateOf(0) }
    var cognitiveStatus by remember { mutableStateOf("") }

    ToolScaffold(
        title = "Cognitive Assessment",
        navController = navController,
        subtitle = "Simplified MoCA-style domain scoring for quick wards screening."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Age") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = education,
                    onValueChange = { education = it },
                    label = { Text("Years of education") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
            Text("Domain scores (choose 0-max value for each)", style = MaterialTheme.typography.bodyLarge)
            ScaleQuestionCard(
                question = "Visuospatial / Executive (0-5)",
                options = (0..5).map { it.toString() },
                selected = visuoExecutive,
                onSelect = { visuoExecutive = it }
            )
            ScaleQuestionCard(
                question = "Naming (0-3)",
                options = (0..3).map { it.toString() },
                selected = naming,
                onSelect = { naming = it }
            )
            ScaleQuestionCard(
                question = "Attention (0-6)",
                options = (0..6).map { it.toString() },
                selected = attention,
                onSelect = { attention = it }
            )
            ScaleQuestionCard(
                question = "Language (0-3)",
                options = (0..3).map { it.toString() },
                selected = language,
                onSelect = { language = it }
            )
            ScaleQuestionCard(
                question = "Abstraction (0-2)",
                options = (0..2).map { it.toString() },
                selected = abstraction,
                onSelect = { abstraction = it }
            )
            ScaleQuestionCard(
                question = "Delayed Recall (0-5)",
                options = (0..5).map { it.toString() },
                selected = delayedRecall,
                onSelect = { delayedRecall = it }
            )
            ScaleQuestionCard(
                question = "Orientation (0-6)",
                options = (0..6).map { it.toString() },
                selected = orientation,
                onSelect = { orientation = it }
            )
            Button(
                onClick = {
                    val eduValue = education.toIntOrNull() ?: 0
                    totalScore = visuoExecutive + naming + attention + language + abstraction + delayedRecall + orientation + if (eduValue >= 12) 1 else 0
                    cognitiveStatus = when {
                        totalScore >= 25 -> "Normal cognition"
                        totalScore >= 18 -> "Mild cognitive impairment"
                        else -> "Possible dementia / major neurocognitive disorder"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate Cognitive Score")
            }
            if (cognitiveStatus.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Total Score: $totalScore", style = MaterialTheme.typography.titleMedium)
                        Text("Screening Interpretation: $cognitiveStatus", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}@OptIn(ExperimentalLayoutApi::class)
@Composable
fun COPDAssessmentScreen(navController: NavController) {
    val questions = listOf(
        "I never cough" to "Cough",
        "I don't have any phlegm (mucus) in my chest at all" to "Phlegm",
        "I don't feel short of breath when I walk up a hill" to "Shortness of breath",
        "I am not limited doing any activities at home" to "Activity limitation",
        "I am confident leaving my home despite my lung condition" to "Confidence leaving home",
        "I sleep soundly" to "Sleep quality",
        "I have lots of energy" to "Energy level"
    )
    val answers = remember { mutableStateListOf(*Array(questions.size) { 0 }) }
    var catScore by remember { mutableStateOf(0) }
    var severity by remember { mutableStateOf("") }

    ToolScaffold(
        title = "COPD Assessment (CAT Score)",
        navController = navController,
        subtitle = "Patient-reported impact of COPD on daily life."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Rate each item from 0 (no impact) to 5 (maximum impact).", style = MaterialTheme.typography.bodyLarge)
            questions.forEachIndexed { index, (question, category) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(question, style = MaterialTheme.typography.bodyMedium)
                        Text("Category: $category", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(8.dp))
                        FlowRow {
                            (0..5).forEach { score ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            if (answers[index] == score) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                            else MaterialTheme.colorScheme.surfaceVariant
                                        )
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    RadioButton(selected = answers[index] == score, onClick = { answers[index] = score })
                                    Text("$score", modifier = Modifier.padding(start = 4.dp))
                                }
                            }
                        }
                    }
                }
            }
            Button(
                onClick = {
                    catScore = answers.sum()
                    severity = when {
                        catScore <= 10 -> "Low impact"
                        catScore <= 20 -> "Medium impact"
                        catScore <= 30 -> "High impact"
                        else -> "Very high impact"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate CAT Score")
            }
            if (catScore > 0) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Total CAT Score: $catScore", style = MaterialTheme.typography.titleMedium)
                        Text("Severity: $severity", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}
@Composable
fun AsthmaControlScreen(navController: NavController) {
    val questions = listOf(
        "In the past 4 weeks, how much of the time did your asthma keep you from getting as much done at work, school or home?",
        "In the past 4 weeks, how often have you had shortness of breath?",
        "In the past 4 weeks, how often did your asthma symptoms (wheezing, coughing, shortness of breath, chest tightness) wake you up at night or earlier than usual in the morning?",
        "In the past 4 weeks, how often have you used your rescue inhaler or nebulizer medication (such as albuterol)?",
        "How would you rate your asthma control during the past 4 weeks?"
    )

    val answers = remember { mutableStateListOf(*Array(5) { 0 }) }
    var actScore by remember { mutableStateOf(0) }
    var controlLevel by remember { mutableStateOf("") }

    ToolScaffold(
        title = "Asthma Control Test (ACT)",
        navController = navController,
        subtitle = "A quick assessment of control over the past four weeks."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            questions.forEachIndexed { index, question ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = question,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        val options = when (index) {
                            0 -> listOf("All of the time", "Most of the time", "Some of the time", "A little of the time", "None of the time")
                            1 -> listOf("More than once a day", "Once a day", "3-6 times a week", "1-2 times a week", "Not at all")
                            2 -> listOf("4 or more nights a week", "2-3 nights a week", "Once a week", "Once or twice", "Not at all")
                            3 -> listOf("3 or more times a day", "1-2 times a day", "2-3 times a week", "Once a week or less", "Not at all")
                            4 -> listOf("Not controlled at all", "Poorly controlled", "Somewhat controlled", "Well controlled", "Completely controlled")
                            else -> emptyList()
                        }

                        options.forEachIndexed { optionIndex, option ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(
                                    selected = answers[index] == optionIndex + 1,
                                    onClick = { answers[index] = optionIndex + 1 }
                                )
                                Text(option, modifier = Modifier.padding(start = 8.dp))
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    actScore = answers.sum()
                    controlLevel = when {
                        actScore >= 20 -> "Well controlled"
                        actScore >= 16 -> "Not well controlled"
                        else -> "Very poorly controlled"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Calculate ACT Score")
            }

            if (controlLevel.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "ACT Score: $actScore/25",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Asthma Control: $controlLevel",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        val recommendations = when (controlLevel) {
                            "Well controlled" -> "Continue current treatment. Regular monitoring recommended."
                            "Not well controlled" -> "Treatment adjustment needed. Consider stepping up therapy."
                            "Very poorly controlled" -> "Urgent treatment review required. Specialist consultation recommended."
                            else -> ""
                        }

                        Text(
                            text = "Recommendations: $recommendations",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun EmergencyGuidelinesScreen(navController: androidx.navigation.NavController) {
    val emergencies = listOf(
        "Cardiac Arrest" to """
            1. Check responsiveness and breathing
            2. Call emergency services immediately
            3. Start CPR: 30 compressions, 2 breaths
            4. Use AED if available
            5. Continue until help arrives
        """.trimIndent(),

        "Heart Attack" to """
            1. Call emergency services immediately
            2. Chew aspirin (if no allergy) - 325mg
            3. Rest in comfortable position
            4. Monitor vital signs
            5. Be prepared for CPR if needed
        """.trimIndent(),

        "Stroke" to """
            1. Note time symptoms started
            2. Call emergency services immediately
            3. FAST assessment:
               - Face: Ask to smile
               - Arms: Ask to raise both arms
               - Speech: Ask to repeat a sentence
               - Time: Call emergency if any abnormal
            4. Keep person comfortable and still
        """.trimIndent(),

        "Severe Allergic Reaction" to """
            1. Call emergency services
            2. Use epinephrine auto-injector if available
            3. Lay person flat, elevate legs if no breathing problems
            4. Start CPR if unconscious
            5. Remove allergen source if possible
        """.trimIndent(),

        "Choking" to """
            1. Encourage coughing
            2. If ineffective: 5 back blows, 5 abdominal thrusts
            3. Alternate until object expelled or person unconscious
            4. If unconscious: Start CPR
            5. Call emergency services
        """.trimIndent(),

        "Seizure" to """
            1. Protect from injury - remove nearby objects
            2. Do not restrain or put anything in mouth
            3. Time the seizure
            4. Call emergency if:
               - First seizure
               - Lasts >5 minutes
               - Person doesn't recover quickly
               - Another seizure follows immediately
               - Person is pregnant, injured, or diabetic
        """.trimIndent()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Emergency Medical Guidelines",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "⚠️ These are general guidelines. Always call emergency services (108) immediately for medical emergencies.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        emergencies.forEach { (emergency, guidelines) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = emergency,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = guidelines,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Important Reminders:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
                Text(
                    text = "• Stay calm and call emergency services first\n• Do not give food or drink to unconscious person\n• Do not attempt to treat if you are unsure\n• Know your location for emergency services\n• Have emergency contact numbers ready",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun OsteoporosisRiskScreen(navController: androidx.navigation.NavController) {
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Female") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var previousFracture by remember { mutableStateOf(false) }
    var parentalHipFracture by remember { mutableStateOf(false) }
    var smoking by remember { mutableStateOf(false) }
    var glucocorticoids by remember { mutableStateOf(false) }
    var rheumatoidArthritis by remember { mutableStateOf(false) }
    var secondaryOsteoporosis by remember { mutableStateOf(false) }
    var alcohol3 by remember { mutableStateOf(false) }
    var femoralNeckBMD by remember { mutableStateOf("") }
    var riskScore by remember { mutableStateOf(0.0) }
    var riskLevel by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Osteoporosis Risk Assessment (FRAX)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "FRAX calculates 10-year probability of major osteoporotic fracture",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Gender", style = MaterialTheme.typography.bodyLarge)
        Row {
            RadioButton(
                selected = gender == "Female",
                onClick = { gender = "Female" }
            )
            Text("Female", modifier = Modifier.padding(start = 8.dp))
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Male",
                onClick = { gender = "Male" }
            )
            Text("Male", modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Height (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = femoralNeckBMD,
            onValueChange = { femoralNeckBMD = it },
            label = { Text("Femoral Neck BMD (g/cm²) - Optional") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Clinical Risk Factors:", style = MaterialTheme.typography.titleMedium)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = previousFracture, onCheckedChange = { previousFracture = it })
            Text("Previous fracture")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = parentalHipFracture, onCheckedChange = { parentalHipFracture = it })
            Text("Parental hip fracture")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = smoking, onCheckedChange = { smoking = it })
            Text("Current smoking")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = glucocorticoids, onCheckedChange = { glucocorticoids = it })
            Text("Glucocorticoid use")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rheumatoidArthritis, onCheckedChange = { rheumatoidArthritis = it })
            Text("Rheumatoid arthritis")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = secondaryOsteoporosis, onCheckedChange = { secondaryOsteoporosis = it })
            Text("Secondary osteoporosis")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = alcohol3, onCheckedChange = { alcohol3 = it })
            Text("Alcohol intake ≥3 units/day")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val a = age.toIntOrNull() ?: 0
                val w = weight.toDoubleOrNull() ?: 0.0
                val h = height.toDoubleOrNull() ?: 0.0
                val bmd = femoralNeckBMD.toDoubleOrNull()
                val result = calculateFRAXRisk(
                    a, gender, w, h, bmd,
                    previousFracture, parentalHipFracture, smoking,
                    glucocorticoids, rheumatoidArthritis, secondaryOsteoporosis, alcohol3
                )
                riskScore = result.first
                riskLevel = result.second
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate FRAX Risk")
        }

        if (riskLevel.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "10-Year Fracture Risk: ${"%.1f".format(riskScore)}%",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Risk Level: $riskLevel",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (riskLevel) {
                        "Low risk" -> "Continue healthy lifestyle. Regular calcium and vitamin D intake recommended."
                        "Intermediate risk" -> "Consider bone mineral density testing. Lifestyle modifications advised."
                        "High risk" -> "Osteoporosis treatment recommended. Consult endocrinologist or rheumatologist."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "FRAX Interpretation:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "• <10%: Low risk\n• 10-20%: Intermediate risk\n• >20%: High risk\n\nFRAX is a screening tool. BMD testing may be needed for definitive diagnosis.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

fun calculateFRAXRisk(
    age: Int, gender: String, weight: Double, height: Double, bmd: Double?,
    previousFracture: Boolean, parentalHipFracture: Boolean, smoking: Boolean,
    glucocorticoids: Boolean, rheumatoidArthritis: Boolean, secondaryOsteoporosis: Boolean,
    alcohol3: Boolean
): Pair<Double, String> {
    // Simplified FRAX calculation (actual FRAX uses complex algorithms with country-specific data)
    var baseRisk = 0.0

    // Age factor
    baseRisk += when {
        age < 50 -> 0.5
        age < 60 -> 1.5
        age < 70 -> 3.0
        age < 80 -> 6.0
        else -> 10.0
    }

    // Gender factor (women higher risk)
    if (gender == "Female") baseRisk *= 1.5

    // BMI factor
    val bmi = if (height > 0) weight / ((height / 100) * (height / 100)) else 25.0
    if (bmi < 20) baseRisk *= 1.3

    // BMD factor (if provided)
    bmd?.let {
        val tScore = (it - 0.8) / 0.1 // Simplified T-score calculation
        if (tScore < -2.5) baseRisk *= 2.0
        else if (tScore < -1.0) baseRisk *= 1.5
    }

    // Clinical risk factors
    var riskMultiplier = 1.0
    if (previousFracture) riskMultiplier *= 1.8
    if (parentalHipFracture) riskMultiplier *= 1.3
    if (smoking) riskMultiplier *= 1.4
    if (glucocorticoids) riskMultiplier *= 1.6
    if (rheumatoidArthritis) riskMultiplier *= 1.4
    if (secondaryOsteoporosis) riskMultiplier *= 1.5
    if (alcohol3) riskMultiplier *= 1.2

    val finalRisk = baseRisk * riskMultiplier

    val riskLevel = when {
        finalRisk < 10 -> "Low risk"
        finalRisk < 20 -> "Intermediate risk"
        else -> "High risk"
    }

    return Pair(finalRisk, riskLevel)
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun KidneyRiskScreen(navController: androidx.navigation.NavController) {
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Female") }
    var systolicBP by remember { mutableStateOf("") }
    var diabetes by remember { mutableStateOf(false) }
    var smoking by remember { mutableStateOf(false) }
    var cardiovascularDisease by remember { mutableStateOf(false) }
    var familyHistory by remember { mutableStateOf(false) }
    var riskScore by remember { mutableStateOf(0) }
    var riskLevel by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Chronic Kidney Disease Risk Calculator",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "CKD Risk Assessment (based on multiple risk factors)",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Gender", style = MaterialTheme.typography.bodyLarge)
        Row {
            RadioButton(
                selected = gender == "Female",
                onClick = { gender = "Female" }
            )
            Text("Female", modifier = Modifier.padding(start = 8.dp))
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Male",
                onClick = { gender = "Male" }
            )
            Text("Male", modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = systolicBP,
            onValueChange = { systolicBP = it },
            label = { Text("Systolic Blood Pressure (mmHg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Risk Factors:", style = MaterialTheme.typography.titleMedium)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = diabetes, onCheckedChange = { diabetes = it })
            Text("Diabetes mellitus")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = smoking, onCheckedChange = { smoking = it })
            Text("Current smoker")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = cardiovascularDisease, onCheckedChange = { cardiovascularDisease = it })
            Text("History of cardiovascular disease")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = familyHistory, onCheckedChange = { familyHistory = it })
            Text("Family history of kidney disease")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val a = age.toIntOrNull() ?: 0
                val bp = systolicBP.toIntOrNull() ?: 0
                val result = calculateKidneyRisk(a, gender, bp, diabetes, smoking, cardiovascularDisease, familyHistory)
                riskScore = result.first
                riskLevel = result.second
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate CKD Risk")
        }

        if (riskLevel.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "CKD Risk Score: $riskScore/20",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Risk Level: $riskLevel",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (riskLevel) {
                        "Low Risk" -> "Maintain healthy lifestyle. Regular health check-ups recommended."
                        "Moderate Risk" -> "Lifestyle modifications needed. Monitor kidney function annually."
                        "High Risk" -> "Increased monitoring required. Consult nephrologist."
                        "Very High Risk" -> "Immediate medical evaluation needed. Specialist referral required."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "CKD Prevention:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Text(
                    text = "• Control blood pressure (<130/80 mmHg)\n• Manage diabetes effectively\n• Maintain healthy weight\n• Regular exercise\n• Avoid smoking\n• Limit salt and protein intake if indicated\n• Regular kidney function tests",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

fun calculateKidneyRisk(
    age: Int,
    gender: String,
    systolicBP: Int,
    diabetes: Boolean,
    smoking: Boolean,
    cvd: Boolean,
    familyHistory: Boolean
): Pair<Int, String> {
    var score = 0

    // Age
    score += when {
        age < 40 -> 0
        age < 50 -> 1
        age < 60 -> 2
        age < 70 -> 3
        else -> 4
    }

    // Gender
    if (gender == "Male") score += 1

    // Blood Pressure
    score += when {
        systolicBP < 120 -> 0
        systolicBP < 140 -> 1
        systolicBP < 160 -> 2
        else -> 3
    }

    // Diabetes
    if (diabetes) score += 3

    // Smoking
    if (smoking) score += 2

    // Cardiovascular disease
    if (cvd) score += 2

    // Family history
    if (familyHistory) score += 1

    val riskLevel = when {
        score <= 3 -> "Low Risk"
        score <= 7 -> "Moderate Risk"
        score <= 12 -> "High Risk"
        else -> "Very High Risk"
    }

    return Pair(score, riskLevel)
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun ThyroidAssessmentScreen(navController: androidx.navigation.NavController) {
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Female") }
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var symptoms by remember { mutableStateOf(setOf<String>()) }
    var riskScore by remember { mutableStateOf(0) }
    var thyroidRisk by remember { mutableStateOf("") }

    val hyperthyroidismSymptoms = listOf(
        "Weight loss despite increased appetite",
        "Rapid heartbeat",
        "Heat intolerance",
        "Tremor",
        "Anxiety or irritability",
        "Increased sweating",
        "Frequent bowel movements",
        "Muscle weakness",
        "Sleep disturbances",
        "Goiter (enlarged thyroid)"
    )

    val hypothyroidismSymptoms = listOf(
        "Weight gain",
        "Fatigue",
        "Cold intolerance",
        "Dry skin",
        "Hair loss",
        "Constipation",
        "Depression",
        "Memory problems",
        "Muscle cramps",
        "Goiter (enlarged thyroid)"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Thyroid Function Assessment",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Gender", style = MaterialTheme.typography.bodyLarge)
        Row {
            RadioButton(
                selected = gender == "Female",
                onClick = { gender = "Female" }
            )
            Text("Female", modifier = Modifier.padding(start = 8.dp))
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Male",
                onClick = { gender = "Male" }
            )
            Text("Male", modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Height (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Hyperthyroidism Symptoms (check all that apply):", style = MaterialTheme.typography.titleMedium)
        hyperthyroidismSymptoms.forEach { symptom ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = symptoms.contains("hyper_$symptom"),
                    onCheckedChange = { checked ->
                        symptoms = if (checked) {
                            symptoms + "hyper_$symptom"
                        } else {
                            symptoms - "hyper_$symptom"
                        }
                    }
                )
                Text(symptom, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Hypothyroidism Symptoms (check all that apply):", style = MaterialTheme.typography.titleMedium)
        hypothyroidismSymptoms.forEach { symptom ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = symptoms.contains("hypo_$symptom"),
                    onCheckedChange = { checked ->
                        symptoms = if (checked) {
                            symptoms + "hypo_$symptom"
                        } else {
                            symptoms - "hypo_$symptom"
                        }
                    }
                )
                Text(symptom, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val a = age.toIntOrNull() ?: 0
                val w = weight.toDoubleOrNull() ?: 0.0
                val h = height.toDoubleOrNull() ?: 0.0
                val result = calculateThyroidRisk(a, gender, w, h, symptoms)
                riskScore = result.first
                thyroidRisk = result.second
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Assess Thyroid Risk")
        }

        if (thyroidRisk.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Thyroid Risk Score: $riskScore/50",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Assessment: $thyroidRisk",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (thyroidRisk) {
                        "Low risk" -> "Continue monitoring thyroid health. Maintain healthy lifestyle."
                        "Moderate risk - possible hyperthyroidism" -> "Consider thyroid function tests. Monitor symptoms closely."
                        "Moderate risk - possible hypothyroidism" -> "Consider thyroid function tests. Monitor symptoms closely."
                        "High risk - hyperthyroidism likely" -> "Urgent medical evaluation recommended. Thyroid function tests needed."
                        "High risk - hypothyroidism likely" -> "Urgent medical evaluation recommended. Thyroid function tests needed."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Thyroid Function Tests:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
                Text(
                    text = "• TSH (Thyroid Stimulating Hormone)\n• Free T4 (Thyroxine)\n• Free T3 (Triiodothyronine)\n• Thyroid Antibodies (if autoimmune suspected)\n\nNote: This assessment is for screening purposes only. Professional medical evaluation is essential for diagnosis.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

fun calculateThyroidRisk(
    age: Int,
    gender: String,
    weight: Double,
    height: Double,
    symptoms: Set<String>
): Pair<Int, String> {
    var score = 0

    // Age factor
    score += when {
        age < 30 -> 0
        age < 50 -> 2
        age < 70 -> 4
        else -> 6
    }

    // Gender factor (women more prone to thyroid disorders)
    if (gender == "Female") score += 3

    // BMI factor
    val bmi = if (height > 0) weight / ((height / 100) * (height / 100)) else 25.0
    if (bmi < 18.5 || bmi > 30) score += 2

    // Symptom scoring
    val hyperSymptoms = symptoms.count { it.startsWith("hyper_") }
    val hypoSymptoms = symptoms.count { it.startsWith("hypo_") }

    score += hyperSymptoms * 2
    score += hypoSymptoms * 2

    val riskLevel = when {
        score <= 5 -> "Low risk"
        score <= 15 && hyperSymptoms > hypoSymptoms -> "Moderate risk - possible hyperthyroidism"
        score <= 15 && hypoSymptoms > hyperSymptoms -> "Moderate risk - possible hypothyroidism"
        score <= 15 -> "Moderate risk - possible thyroid dysfunction"
        hyperSymptoms > hypoSymptoms -> "High risk - hyperthyroidism likely"
        hypoSymptoms > hyperSymptoms -> "High risk - hypothyroidism likely"
        else -> "High risk - thyroid dysfunction likely"
    }

    return Pair(score, riskLevel)
}

private fun calculateHypertensionScore(
    age: Float,
    bmi: Double,
    familyHistory: Boolean,
    highSalt: Boolean,
    stress: Boolean,
    tobacco: Boolean,
    alcohol: Boolean
): Int {
    var score = 0
    score += when {
        age < 35f -> 0
        age < 45f -> 1
        age < 55f -> 2
        else -> 3
    }
    score += when {
        bmi < 25 -> 0
        bmi < 30 -> 1
        else -> 2
    }
    if (familyHistory) score += 2
    if (highSalt) score += 1
    if (stress) score += 1
    if (tobacco) score += 1
    if (alcohol) score += 1
    return score
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun CESDepressionScreen(navController: androidx.navigation.NavController) {
    val questions = listOf(
        "I was bothered by things that usually don't bother me.",
        "I did not feel like eating; my appetite was poor.",
        "I felt that I could not shake off the blues even with help from my family or friends.",
        "I felt I was just as good as other people.",
        "I had trouble keeping my mind on what I was doing.",
        "I felt depressed.",
        "I felt that everything I did was an effort.",
        "I felt hopeful about the future.",
        "I thought my life had been a failure.",
        "I felt fearful.",
        "My sleep was restless.",
        "I was happy.",
        "I talked less than usual.",
        "I felt lonely.",
        "People were unfriendly.",
        "I enjoyed life.",
        "I had crying spells.",
        "I felt sad.",
        "I felt that people disliked me.",
        "I could not get 'going'."
    )

    val answers = remember { mutableStateListOf(*Array(20) { 0 }) }
    var totalScore by remember { mutableStateOf(0) }
    var depressionLevel by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Center for Epidemiologic Studies Depression Scale (CES-D)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Rate each item for the past week (0=Rarely/none of the time, 1=Some/a little of the time, 2=Occasionally/moderate amount, 3=Most/all of the time):",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        questions.forEachIndexed { index, question ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "${index + 1}. $question",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Row {
                        (0..3).forEach { score ->
                            RadioButton(
                                selected = answers[index] == score,
                                onClick = { answers[index] = score }
                            )
                            Text("$score", modifier = Modifier.padding(start = 4.dp, end = 8.dp))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                totalScore = answers.sum()
                depressionLevel = when {
                    totalScore >= 16 -> "Depressed"
                    totalScore >= 10 -> "Mild depression"
                    else -> "Not depressed"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate CES-D Score")
        }

        if (depressionLevel.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "CES-D Score: $totalScore/60",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Depression Level: $depressionLevel",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (depressionLevel) {
                        "Not depressed" -> "Continue monitoring mental health. Maintain healthy lifestyle."
                        "Mild depression" -> "Consider counseling or support groups. Monitor symptoms closely."
                        "Depressed" -> "Professional mental health evaluation recommended. Consider therapy and/or medication."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "CES-D Scoring:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = "• 0-9: Not depressed\n• 10-15: Mild depression\n• 16-60: Depressed\n\nNote: CES-D is a screening tool, not a diagnostic instrument. Professional evaluation is recommended for scores ≥16.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun PainAssessmentScreen(navController: androidx.navigation.NavController) {
    var painLevel by remember { mutableStateOf(0f) }
    var painDescription by remember { mutableStateOf("") }
    var painLocation by remember { mutableStateOf("") }
    var painDuration by remember { mutableStateOf("") }
    var aggravatingFactors by remember { mutableStateOf("") }
    var relievingFactors by remember { mutableStateOf("") }

    val painLevels = listOf(
        "0: No pain" to "No pain at all",
        "1-3: Mild pain" to "Noticeable but not bothersome",
        "4-6: Moderate pain" to "Interferes with daily activities",
        "7-9: Severe pain" to "Unable to perform daily activities",
        "10: Worst pain" to "Worst pain imaginable"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Pain Assessment (Visual Analog Scale)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Rate your pain on a scale of 0-10:",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = "Current Pain Level: ${painLevel.toInt()}/10",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Slider(
                    value = painLevel,
                    onValueChange = { painLevel = it },
                    valueRange = 0f..10f,
                    steps = 9,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("0", style = MaterialTheme.typography.bodySmall)
                    Text("10", style = MaterialTheme.typography.bodySmall)
                }

                Text(
                    text = "No Pain",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.Start)
                )
                Text(
                    text = "Worst Pain Imaginable",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = painLocation,
            onValueChange = { painLocation = it },
            label = { Text("Pain Location") },
            placeholder = { Text("Where is the pain located?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = painDuration,
            onValueChange = { painDuration = it },
            label = { Text("Pain Duration") },
            placeholder = { Text("How long have you had this pain?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = painDescription,
            onValueChange = { painDescription = it },
            label = { Text("Pain Description") },
            placeholder = { Text("Describe the pain (sharp, dull, burning, etc.)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = aggravatingFactors,
            onValueChange = { aggravatingFactors = it },
            label = { Text("Aggravating Factors") },
            placeholder = { Text("What makes the pain worse?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = relievingFactors,
            onValueChange = { relievingFactors = it },
            label = { Text("Relieving Factors") },
            placeholder = { Text("What makes the pain better?") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Pain Level Interpretation:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )

                val currentLevel = when (painLevel.toInt()) {
                    0 -> painLevels[0]
                    in 1..3 -> painLevels[1]
                    in 4..6 -> painLevels[2]
                    in 7..9 -> painLevels[3]
                    10 -> painLevels[4]
                    else -> Pair("Unknown", "Unable to determine")
                }

                Text(
                    text = "${currentLevel.first}: ${currentLevel.second}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                val recommendations = when (painLevel.toInt()) {
                    0 -> "No pain management needed. Continue monitoring."
                    in 1..3 -> "Mild pain. Consider over-the-counter pain relievers if needed."
                    in 4..6 -> "Moderate pain. Consult healthcare provider for pain management."
                    in 7..9 -> "Severe pain. Medical evaluation required."
                    10 -> "Critical pain. Seek immediate medical attention."
                    else -> "Please assess pain level properly."
                }

                Text(
                    text = "Recommendations: $recommendations",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun FunctionalAssessmentScreen(navController: androidx.navigation.NavController) {
    val activities = listOf(
        "Feeding" to listOf("Unable" to 0, "Needs help" to 5, "Independent" to 10),
        "Bathing" to listOf("Dependent" to 0, "Independent" to 5),
        "Grooming" to listOf("Needs help" to 0, "Independent" to 5),
        "Dressing" to listOf("Dependent" to 0, "Needs help" to 5, "Independent" to 10),
        "Bowels" to listOf("Incontinent" to 0, "Occasional accident" to 5, "Continent" to 10),
        "Bladder" to listOf("Incontinent/catheter" to 0, "Occasional accident" to 5, "Continent" to 10),
        "Toilet use" to listOf("Dependent" to 0, "Needs some help" to 5, "Independent" to 10),
        "Transfers" to listOf("Unable/immediate help" to 0, "Major help" to 5, "Minor help" to 10, "Independent" to 15),
        "Mobility" to listOf("Immobile" to 0, "Wheelchair independent" to 5, "Walks with help" to 10, "Independent" to 15),
        "Stairs" to listOf("Unable" to 0, "Needs help" to 5, "Independent" to 10)
    )

    val scores = remember { mutableStateListOf(*Array(10) { 0 }) }
    var totalScore by remember { mutableStateOf(0) }
    var independence by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Functional Assessment (Barthel Index)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Modified Barthel Index - Activities of Daily Living",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        activities.forEachIndexed { index, (activity, options) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = activity,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    options.forEach { (option, score) ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = scores[index] == score,
                                onClick = {
                                    scores[index] = score
                                    totalScore = scores.sum()
                                    independence = when {
                                        totalScore >= 90 -> "Independent"
                                        totalScore >= 70 -> "Minimal assistance needed"
                                        totalScore >= 40 -> "Moderate assistance needed"
                                        totalScore >= 20 -> "Severe dependence"
                                        else -> "Total dependence"
                                    }
                                }
                            )
                            Text("$option ($score points)", modifier = Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                totalScore = scores.sum()
                independence = when {
                    totalScore >= 90 -> "Independent"
                    totalScore >= 70 -> "Minimal assistance needed"
                    totalScore >= 40 -> "Moderate assistance needed"
                    totalScore >= 20 -> "Severe dependence"
                    else -> "Total dependence"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Barthel Score")
        }

        if (independence.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Barthel Score: $totalScore/100",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Functional Independence: $independence",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (independence) {
                        "Independent" -> "No assistance needed. Encourage independence and regular activities."
                        "Minimal assistance needed" -> "Supervision for complex tasks. Assistive devices may help."
                        "Moderate assistance needed" -> "Assistance with ADLs required. Consider home care services."
                        "Severe dependence" -> "Significant assistance needed. Consider institutional care."
                        "Total dependence" -> "Complete care required. Medical and nursing care essential."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Barthel Index Categories:",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "• 90-100: Independent\n• 70-89: Minimal assistance\n• 40-69: Moderate assistance\n• 20-39: Severe dependence\n• 0-19: Total dependence",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun QualityOfLifeScreen(navController: androidx.navigation.NavController) {
    val domains = listOf(
        "Physical Health" to listOf(
            "To what extent do you feel that physical pain prevents you from doing what you need to do?",
            "How much do you need any medical treatment to function in your daily life?",
            "How much do you enjoy life?",
            "To what extent do you feel your life to be meaningful?",
            "How well are you able to concentrate?",
            "How safe do you feel in your daily life?",
            "How healthy is your physical environment?"
        ),
        "Psychological" to listOf(
            "How much do you enjoy life?",
            "To what extent do you feel your life to be meaningful?",
            "How well are you able to concentrate?",
            "How satisfied are you with yourself?",
            "How often do you have negative feelings such as blue mood, despair, anxiety, depression?"
        ),
        "Social Relationships" to listOf(
            "How satisfied are you with your personal relationships?",
            "How satisfied are you with the support you get from your friends?",
            "How satisfied are you with the conditions of your living place?",
            "How satisfied are you with your access to health services?"
        ),
        "Environment" to listOf(
            "How healthy is your physical environment?",
            "Do you have enough energy for everyday life?",
            "How satisfied are you with your ability to perform your daily living activities?",
            "How satisfied are you with your capacity for work?"
        )
    )

    val answers = remember { mutableStateListOf(*Array(26) { 3 }) } // Default to 3 (Neither poor nor good)
    var overallScore by remember { mutableStateOf(0.0) }
    var qualityLevel by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "WHO Quality of Life Assessment (WHOQOL-BREF)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Rate each item on a scale from 1-5 (1=Very poor/Very dissatisfied, 5=Very good/Very satisfied):",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        var questionIndex = 0
        domains.forEach { (domain, questions) ->
            Text(
                text = domain,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            questions.forEach { question ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = question,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Row {
                            (1..5).forEach { score ->
                                RadioButton(
                                    selected = answers[questionIndex] == score,
                                    onClick = { answers[questionIndex] = score }
                                )
                                Text("$score", modifier = Modifier.padding(start = 4.dp, end = 8.dp))
                            }
                        }
                    }
                }
                questionIndex++
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Calculate domain scores and overall quality of life
                val physicalScore = (answers.slice(0..6).sum().toDouble() / 7) * 4
                val psychologicalScore = (answers.slice(7..11).sum().toDouble() / 5) * 4
                val socialScore = (answers.slice(12..15).sum().toDouble() / 4) * 4
                val environmentScore = (answers.slice(16..19).sum().toDouble() / 4) * 4

                overallScore = (physicalScore + psychologicalScore + socialScore + environmentScore) / 4

                qualityLevel = when {
                    overallScore >= 4.0 -> "Excellent quality of life"
                    overallScore >= 3.5 -> "Good quality of life"
                    overallScore >= 3.0 -> "Fair quality of life"
                    overallScore >= 2.5 -> "Poor quality of life"
                    else -> "Very poor quality of life"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Quality of Life Score")
        }

        if (qualityLevel.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Overall Quality of Life Score: ${"%.1f".format(overallScore)}/20",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Quality Level: $qualityLevel",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    val recommendations = when (qualityLevel) {
                        "Excellent quality of life" -> "Continue maintaining healthy lifestyle and social connections."
                        "Good quality of life" -> "Focus on maintaining physical and mental health."
                        "Fair quality of life" -> "Consider interventions to improve specific life domains."
                        "Poor quality of life" -> "Comprehensive assessment and support needed."
                        "Very poor quality of life" -> "Urgent professional help and support services required."
                        else -> ""
                    }

                    Text(
                        text = "Recommendations: $recommendations",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "WHOQOL-BREF Domains:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "• Physical Health: Pain, medical treatment, energy, mobility\n• Psychological: Positive feelings, cognition, self-esteem\n• Social Relationships: Personal relationships, social support\n• Environment: Physical safety, home environment, financial resources",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun VaccinationScheduleScreen(navController: androidx.navigation.NavController) {
    var selectedAge by remember { mutableStateOf("Infant (0-12 months)") }

    val ageGroups = listOf(
        "Infant (0-12 months)",
        "Toddler (1-2 years)",
        "Preschool (3-5 years)",
        "School Age (6-12 years)",
        "Adolescent (13-18 years)",
        "Adult (19-49 years)",
        "Older Adult (50+ years)"
    )

    val vaccinationSchedules = mapOf(
        "Infant (0-12 months)" to """
            • BCG: At birth
            • Hepatitis B: At birth, 6 weeks, 14 weeks
            • OPV/IPV: At birth, 6, 10, 14 weeks, 15-18 months
            • DPT: 6, 10, 14 weeks, 15-18 months
            • Hib: 6, 10, 14 weeks, 15-18 months
            • Rotavirus: 6, 10, 14 weeks
            • PCV: 6, 10, 14 weeks, 15-18 months
            • Measles: 9-12 months
            • Vitamin A: 9 months, 15-18 months
        """.trimIndent(),

        "Toddler (1-2 years)" to """
            • DPT Booster: 15-18 months
            • OPV/IPV Booster: 15-18 months
            • Hib Booster: 15-18 months
            • MMR: 15-18 months
            • Typhoid: 2 years
            • Hepatitis A: 12-23 months
            • Chickenpox: 15-18 months
            • Vitamin A: Annual
        """.trimIndent(),

        "Preschool (3-5 years)" to """
            • DPT Booster: 4-6 years
            • OPV Booster: 4-6 years
            • MMR: 4-6 years
            • Typhoid: Every 3 years
            • Vitamin A: Annual
            • Flu Vaccine: Annual (seasonal)
        """.trimIndent(),

        "School Age (6-12 years)" to """
            • DT/Td: 6 years, 10 years
            • Typhoid: Every 3 years
            • Hepatitis B: If not completed
            • HPV: 9-14 years (2 doses)
            • Vitamin A: Annual
            • Flu Vaccine: Annual
        """.trimIndent(),

        "Adolescent (13-18 years)" to """
            • Td/Tdap: Every 10 years
            • HPV: If not completed (up to 26 years)
            • Meningococcal: 11-18 years
            • Typhoid: Every 3 years
            • Hepatitis B: If not vaccinated
            • Flu Vaccine: Annual
            • COVID-19: As per guidelines
        """.trimIndent(),

        "Adult (19-49 years)" to """
            • Td/Tdap: Every 10 years
            • Flu Vaccine: Annual
            • COVID-19: As per guidelines
            • Typhoid: Every 3 years (if indicated)
            • Hepatitis B: If not vaccinated
            • HPV: Up to 26 years (if not completed)
            • Pneumococcal: 19-64 years (if indicated)
        """.trimIndent(),

        "Older Adult (50+ years)" to """
            • Flu Vaccine: Annual
            • Pneumococcal: 65+ years
            • Td/Tdap: Every 10 years
            • Shingles: 50+ years (2 doses)
            • COVID-19: As per guidelines
            • Typhoid: Every 3 years (if indicated)
        """.trimIndent()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Vaccination Schedule",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Select Age Group:",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        ageGroups.forEach { ageGroup ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedAge == ageGroup,
                    onClick = { selectedAge = ageGroup }
                )
                Text(
                    text = ageGroup,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Recommended Vaccinations for $selectedAge:",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = vaccinationSchedules[selectedAge] ?: "Schedule not available",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Important Notes:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "• Consult your healthcare provider for personalized vaccination advice\n• Some vaccines may have contraindications\n• Keep vaccination records updated\n• Follow national immunization schedule\n• Vaccines are most effective when given on time",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Suppress("UNUSED_PARAMETER")
@Composable
fun AboutScreen(navController: androidx.navigation.NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Health Education App",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Version 2.0",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Developed by",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Dr Siddalingaiah H S",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Text(
                    text = "Professor of Community Medicine",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Shridevi Institute of Medical Sciences and Research Hospital, Tumkur",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Text(
                    text = "Email: hssling@yahoo.com",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Phone: 8941087719",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Comprehensive evidence-based health assessment tools for public health professionals, powered by WHO guidelines, NFHS-5, SRS data.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolScaffold(
    title: String,
    navController: NavController,
    subtitle: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val scrollState = rememberScrollState()
    Scaffold(
        topBar = {
    CenterAlignedTopAppBar(
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            content()
        }
    }
}

@Composable
private fun BulletList(items: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.forEach { item ->
            Text(
                text = "• $item",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun PregnancyRiskScreen(navController: NavController) {
    var age by remember { mutableStateOf(20f) }
    var gravida by remember { mutableStateOf(1f) }
    var previousPreEclampsia by remember { mutableStateOf(false) }
    var gestationalDiabetes by remember { mutableStateOf(false) }
    var chronicHypertension by remember { mutableStateOf(false) }
    var multipleGestation by remember { mutableStateOf(false) }
    var anemia by remember { mutableStateOf(false) }

    val primigravida = gravida < 1.5
    val scoredFactors = listOf(
        previousPreEclampsia to 3,
        chronicHypertension to 2,
        gestationalDiabetes to 2,
        multipleGestation to 2,
        anemia to 1,
        (age >= 35f) to 2,
        primigravida to 1
    )
    val riskScore = scoredFactors.sumOf { if (it.first) it.second else 0 }
    val riskLevel = when {
        riskScore >= 6 -> "High risk pregnancy; multidisciplinary review."
        riskScore >= 3 -> "Moderate risk; intensified antenatal monitoring."
        else -> "Low risk; routine antenatal care with healthy lifestyle guidance."
    }

    ToolScaffold(
        title = "High-Risk Pregnancy Screening",
        navController = navController,
        subtitle = "Quick checklist for antenatal risk stratification."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Age: ${age.toInt()} years")
            Slider(value = age, onValueChange = { age = it }, valueRange = 16f..45f, steps = 29)
            Text("Gravida: ${gravida.toInt()}")
            Slider(value = gravida, onValueChange = { gravida = it }, valueRange = 1f..5f, steps = 4)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = previousPreEclampsia, onCheckedChange = { previousPreEclampsia = it })
                Text("Previous preeclampsia/eclampsia")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = gestationalDiabetes, onCheckedChange = { gestationalDiabetes = it })
                Text("Gestational diabetes history")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = chronicHypertension, onCheckedChange = { chronicHypertension = it })
                Text("Chronic hypertension")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = multipleGestation, onCheckedChange = { multipleGestation = it })
                Text("Multiple gestation")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = anemia, onCheckedChange = { anemia = it })
                Text("Anemia or hemoglobin <11 g/dL")
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Pregnancy risk score: $riskScore", style = MaterialTheme.typography.titleLarge)
                    Text(riskLevel, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun FallRiskScreen(navController: NavController) {
    var age by remember { mutableStateOf(65f) }
    var historyOfFalls by remember { mutableStateOf(false) }
    var gaitInstability by remember { mutableStateOf(false) }
    var visionImpairment by remember { mutableStateOf(false) }
    var medications by remember { mutableStateOf(false) }
    var cognitiveConcerns by remember { mutableStateOf(false) }

    val score = listOf(
        (age >= 65f) to 1,
        historyOfFalls to 3,
        gaitInstability to 2,
        visionImpairment to 1,
        medications to 2,
        cognitiveConcerns to 1
    ).sumOf { if (it.first) it.second else 0 }

    val risk = when {
        score >= 6 -> "High risk of falls; implement multifactorial prevention."
        score >= 3 -> "Moderate risk; screen gait and home safety."
        else -> "Low risk; reinforce balance exercises."
    }

    ToolScaffold(
        title = "Fall Risk Assessment",
        navController = navController,
        subtitle = "Brief scale for geriatric safety planning."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Age: ${age.toInt()} years")
            Slider(value = age, onValueChange = { age = it }, valueRange = 60f..100f, steps = 40)
            listOf(
                historyOfFalls to "History of falls in past year",
                gaitInstability to "Gait or balance difficulty",
                visionImpairment to "Vision impairment/loss",
                medications to "Polypharmacy (≥4 meds)",
                cognitiveConcerns to "Any new cognitive complaints"
            ).forEach { (state, label) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = state, onCheckedChange = { newValue ->
                        when (label) {
                            "History of falls in past year" -> historyOfFalls = newValue
                            "Gait or balance difficulty" -> gaitInstability = newValue
                            "Vision impairment/loss" -> visionImpairment = newValue
                            "Polypharmacy (≥4 meds)" -> medications = newValue
                            "Any new cognitive complaints" -> cognitiveConcerns = newValue
                        }
                    })
                    Text(label, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Fall risk score: $score", style = MaterialTheme.typography.titleLarge)
                    Text(risk, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun CVDRiskScreen(navController: NavController) {
    var age by remember { mutableStateOf(45f) }
    var gender by remember { mutableStateOf("Male") }
    var totalChol by remember { mutableStateOf(200f) }
    var hdl by remember { mutableStateOf(50f) }
    var systolic by remember { mutableStateOf(130f) }
    var smoker by remember { mutableStateOf(false) }
    var diabetic by remember { mutableStateOf(false) }
    var onTreatment by remember { mutableStateOf(false) }

    val points = mutableListOf<Int>()
    when {
        age < 45 -> points += 1
        age < 55 -> points += 2
        age < 65 -> points += 4
        age < 75 -> points += 6
        else -> points += 8
    }
    points += if (gender == "Male") 2 else 1
    points += when {
        totalChol >= 280 -> 4
        totalChol >= 240 -> 3
        totalChol >= 200 -> 2
        else -> 1
    }
    points += when {
        hdl >= 60 -> 0
        hdl >= 40 -> 1
        else -> 2
    }
    points += when {
        systolic >= 160 -> 3
        systolic >= 140 -> 2
        systolic >= 120 -> 1
        else -> 0
    }
    if (smoker) points += 3
    if (diabetic) points += 4
    if (onTreatment) points += 2

    val totalPoints = points.sum()
    val estimatedRisk = ((totalPoints / 60.0) * 100).coerceIn(2.0, 90.0)
    val interpretation = when {
        estimatedRisk < 5 -> "Low estimated 10-year risk (<5%)."
        estimatedRisk < 10 -> "Moderate risk (5-10%); reinforce lifestyle."
        else -> "High risk (≥10%); consider further evaluation and therapy."
    }

    ToolScaffold(
        title = "CVD Risk Assessment",
        navController = navController,
        subtitle = "Simplified ASCVD-style score for general practice."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Age: ${age.toInt()} years")
            Slider(value = age, onValueChange = { age = it }, valueRange = 30f..80f, steps = 50)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column {
                    Text("Total cholesterol: ${totalChol.toInt()} mg/dL")
                    Slider(value = totalChol, onValueChange = { totalChol = it }, valueRange = 150f..320f, steps = 34)
                }
            }
            Text("HDL cholesterol: ${hdl.toInt()} mg/dL")
            Slider(value = hdl, onValueChange = { hdl = it }, valueRange = 20f..90f, steps = 14)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = systolic.toInt().toString(),
                    onValueChange = { systolic = it.toFloatOrNull() ?: systolic },
                    label = { Text("Systolic BP") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = gender == "Male", onClick = { gender = "Male" })
                        Text("Male")
                        Spacer(modifier = Modifier.width(12.dp))
                        RadioButton(selected = gender == "Female", onClick = { gender = "Female" })
                        Text("Female")
                    }
                }
            }
            listOf(
                Pair(smoker, "Current smoker") to { value: Boolean -> smoker = value },
                Pair(diabetic, "Diabetes mellitus") to { value: Boolean -> diabetic = value },
                Pair(onTreatment, "On BP treatment") to { value: Boolean -> onTreatment = value }
            ).forEach { (statePair, setter) ->
                val (state, label) = statePair
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = state, onCheckedChange = setter)
                    Text(label, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Estimated 10-year risk: ${String.format("%.1f", estimatedRisk)}%", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun DiabetesRiskScreen(navController: NavController) {
    var age by remember { mutableStateOf(45f) }
    var bmi by remember { mutableStateOf(24f) }
    var waist by remember { mutableStateOf(85f) }
    var physicalActivity by remember { mutableStateOf(true) }
    var healthyDiet by remember { mutableStateOf(true) }
    var familyHistory by remember { mutableStateOf(false) }
    var hypertension by remember { mutableStateOf(false) }

    val points = mutableListOf<Int>()
    when {
        age < 45 -> points += 0
        age < 55 -> points += 2
        age < 65 -> points += 3
        else -> points += 4
    }
    points += when {
        bmi < 25 -> 0
        bmi < 30 -> 1
        else -> 3
    }
    points += if (waist >= 90 || waist >= 80) 2 else 0
    points += if (!physicalActivity) 2 else 0
    points += if (!healthyDiet) 1 else 0
    points += if (familyHistory) 2 else 0
    points += if (hypertension) 2 else 0

    val totalPoints = points.sum()
    val interpretation = when {
        totalPoints >= 10 -> "High risk for type 2 diabetes; oral glucose tolerance recommended."
        totalPoints >= 5 -> "Moderate risk; schedule fasting glucose and lifestyle counseling."
        else -> "Low risk; continue healthy lifestyle with periodic screening."
    }

    ToolScaffold(
        title = "Diabetes Risk Calculator",
        navController = navController,
        subtitle = "FINDRISC-inspired score for early detection."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Age: ${age.toInt()} yrs")
            Slider(value = age, onValueChange = { age = it }, valueRange = 25f..70f, steps = 45)
            Text("BMI: ${String.format("%.1f", bmi)}")
            Slider(value = bmi, onValueChange = { bmi = it }, valueRange = 16f..40f, steps = 24)
            Text("Waist circumference: ${waist.toInt()} cm")
            Slider(value = waist, onValueChange = { waist = it }, valueRange = 60f..120f, steps = 18)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = physicalActivity, onCheckedChange = { physicalActivity = it })
                Text("Engages in physical activity ≥30 min/day")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = healthyDiet, onCheckedChange = { healthyDiet = it })
                Text("Consumes daily fruits/vegetables")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = familyHistory, onCheckedChange = { familyHistory = it })
                Text("First-degree relative with diabetes")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = hypertension, onCheckedChange = { hypertension = it })
                Text("History of hypertension")
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total FINDRISC score: $totalPoints", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun HypertensionRiskScreen(navController: NavController) {
    var age by remember { mutableStateOf(45f) }
    var weight by remember { mutableStateOf(70f) }
    var height by remember { mutableStateOf(170f) }
    var familyHistory by remember { mutableStateOf(false) }
    var highSalt by remember { mutableStateOf(false) }
    var stress by remember { mutableStateOf(false) }
    var tobacco by remember { mutableStateOf(false) }
    var alcohol by remember { mutableStateOf(false) }

    val bmiValue = if (height > 0) weight / ((height / 100).pow(2)) else 0f
    val totalScore = calculateHypertensionScore(age, bmiValue.toDouble(), familyHistory, highSalt, stress, tobacco, alcohol)

    val interpretation = when (totalScore) {
        in 0..3 -> "Low risk; reinforce lifestyle modifications."
        in 4..6 -> "Moderate risk; monitor BP and counsel on salt, weight."
        else -> "High risk; consider diagnostic evaluation and treatment."
    }

    ToolScaffold(
        title = "Hypertension Risk Calculator",
        navController = navController,
        subtitle = "Summary of risk factors with interpretation."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Age: ${age.toInt()} years")
            Slider(value = age, onValueChange = { age = it }, valueRange = 18f..80f, steps = 62)
            Text("BMI: ${String.format("%.1f", bmiValue)}")
            Slider(value = weight, onValueChange = { weight = it }, valueRange = 40f..120f, steps = 80)
            Slider(value = height, onValueChange = { height = it }, valueRange = 140f..200f, steps = 60)
            listOf(
                Pair(familyHistory, "First-degree family history of hypertension") to { value: Boolean -> familyHistory = value },
                Pair(highSalt, "High dietary salt intake") to { value: Boolean -> highSalt = value },
                Pair(stress, "Persistent psychosocial stress") to { value: Boolean -> stress = value },
                Pair(tobacco, "Tobacco use") to { value: Boolean -> tobacco = value },
                Pair(alcohol, "Daily alcohol consumption") to { value: Boolean -> alcohol = value }
            ).forEach { (statePair, setter) ->
                val (state, label) = statePair
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = state, onCheckedChange = setter)
                    Text(label, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Hypertension risk score: $totalScore", style = MaterialTheme.typography.titleLarge)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}


@Composable
fun StrokeRiskScreen(navController: NavController) {
    val factors = listOf(
        "Congestive heart failure / LV dysfunction" to 1,
        "Hypertension" to 1,
        "Age ≥75 years" to 2,
        "Diabetes mellitus" to 1,
        "Stroke / TIA / thromboembolism history" to 2,
        "Vascular disease (MI, PAD)" to 1,
        "Age 65-74 years" to 1,
        "Female sex" to 1
    )
    val selections = remember { mutableStateListOf(*Array(factors.size) { false }) }

    ToolScaffold(
        title = "Stroke Risk (CHA₂DS₂-VASc)",
        navController = navController,
        subtitle = "Assess risk in atrial fibrillation before considering anticoagulation."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            factors.forEachIndexed { index, (label, points) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = selections[index],
                        onCheckedChange = { selections[index] = it }
                    )
                    Text("$label (+$points)", modifier = Modifier.padding(start = 8.dp))
                }
            }
            val total = selections.mapIndexed { idx, selected -> if (selected) factors[idx].second else 0 }.sum()
            val interpretation = when {
                total == 0 -> "Low stroke risk (no anticoagulation usually needed)"
                total == 1 -> "Consider anticoagulation after shared decision-making"
                total >= 2 -> "Moderate to high risk – anticoagulation advised unless contraindicated"
                else -> "Undetermined"
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("CHA₂DS₂-VASc Score: $total", style = MaterialTheme.typography.titleMedium)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
@Composable
fun PEAssessmentScreen(navController: NavController) {
    val criteria = listOf(
        "Clinical signs of DVT" to 3.0,
        "PE most likely diagnosis" to 3.0,
        "Heart rate > 100 bpm" to 1.5,
        "Immobilization ≥3 days / recent surgery" to 1.5,
        "Previous DVT or PE" to 1.5,
        "Hemoptysis" to 1.0,
        "Active cancer (within 6 months)" to 1.0
    )
    val selections = remember { mutableStateListOf(*Array(criteria.size) { false }) }

    ToolScaffold(
        title = "Pulmonary Embolism Risk (Wells Score)",
        navController = navController,
        subtitle = "Rapid decision tool before ordering imaging."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            criteria.forEachIndexed { index, (label, points) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = selections[index],
                        onCheckedChange = { selections[index] = it }
                    )
                    Text("$label (+${points.toInt()})", modifier = Modifier.padding(start = 8.dp))
                }
            }
            val total = selections.mapIndexed { idx, selected -> if (selected) criteria[idx].second else 0.0 }.sum()
            val interpretation = when {
                total > 4 -> "PE likely – proceed to imaging (CT pulmonary angiography)."
                total >= 2 -> "PE possible – consider D-dimer and further evaluation."
                else -> "PE unlikely – consider alternative diagnoses."
            }
            val formattedScore = "%.1f".format(total)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Revised Wells Score: $formattedScore", style = MaterialTheme.typography.titleMedium)
                    Text(interpretation, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
@Composable
fun SepsisScreen(navController: NavController) {
    var alteredMentation by remember { mutableStateOf(false) }
    var highRespRate by remember { mutableStateOf(false) }
    var lowBloodPressure by remember { mutableStateOf(false) }

    ToolScaffold(
        title = "Sepsis qSOFA",
        navController = navController,
        subtitle = "Quick bedside screening for adults with suspected infection."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = alteredMentation, onCheckedChange = { alteredMentation = it })
                Text("Altered mentation (GCS < 15)", modifier = Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = highRespRate, onCheckedChange = { highRespRate = it })
                Text("Respiratory rate ≥ 22/min", modifier = Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = lowBloodPressure, onCheckedChange = { lowBloodPressure = it })
                Text("Systolic BP ≤ 100 mmHg", modifier = Modifier.padding(start = 8.dp))
            }
            val score = listOf(alteredMentation, highRespRate, lowBloodPressure).count { it }
            val interpretation = if (score >= 2) {
                "Score ≥2: High risk of poor outcome. Escalate care, order lactate, and start sepsis bundle."
            } else {
                "Score <2: Continue monitoring; repeat qSOFA and consider SIRS/NEWS if needed."
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("qSOFA Score: $score", style = MaterialTheme.typography.titleMedium)
                    Text(interpretation, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
@Composable
fun MalnutritionRiskScreen(navController: NavController) {
    val indicators = listOf(
        "Appetite loss",
        "Weight loss last 3 months",
        "Reduced mobility",
        "Recent psychological stress or acute disease",
        "Neuropsychological impairment",
        "Low BMI or small calf circumference"
    )
    val selections = remember { mutableStateListOf(*Array(indicators.size) { false }) }

    ToolScaffold(
        title = "Malnutrition Risk (MNA-SF)",
        navController = navController,
        subtitle = "Mini Nutritional Assessment short form for older adults."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            indicators.forEachIndexed { index, item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = selections[index], onCheckedChange = { selections[index] = it })
                    Text(item, modifier = Modifier.padding(start = 8.dp))
                }
            }
            val riskPoints = selections.count { it }
            val interpretation = when {
                riskPoints <= 1 -> "Normal nutritional status"
                riskPoints <= 3 -> "At risk of malnutrition"
                else -> "Malnourished – urgent nutritional intervention"
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Positive indicators: $riskPoints", style = MaterialTheme.typography.titleMedium)
                    Text("Interpretation: $interpretation", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
@Composable
fun TBScreeningScreen(navController: NavController) {
    val symptoms = listOf(
        "Cough ≥ 2 weeks",
        "Fever",
        "Night sweats",
        "Weight loss",
        "Hemoptysis"
    )
    val selections = remember { mutableStateListOf(*Array(symptoms.size) { false }) }

    ToolScaffold(
        title = "TB Symptom Screening",
        navController = navController,
        subtitle = "Pulmonary tuberculosis triage checklist."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            symptoms.forEachIndexed { index, symptom ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = selections[index], onCheckedChange = { selections[index] = it })
                    Text(symptom, modifier = Modifier.padding(start = 8.dp))
                }
            }
            val positiveCount = selections.count { it }
            val action = if (positiveCount >= 2) {
                "Collect sputum for CBNAAT/AFB and order chest X-ray."
            } else {
                "Monitor symptoms; repeat screening if symptoms persist."
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Positive symptoms: $positiveCount", style = MaterialTheme.typography.titleMedium)
                    Text(action, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
@Composable
fun AnthropometryRiskScreen(navController: NavController) {
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var waist by remember { mutableStateOf("") }
    var hip by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Male") }

    ToolScaffold(
        title = "Anthropometry & Metabolic Risk",
        navController = navController,
        subtitle = "BMI and waist-hip ratio provide early insight into cardiometabolic health."
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = gender == "Male", onClick = { gender = "Male" })
            Text("Male", modifier = Modifier.padding(start = 8.dp))
            Spacer(modifier = Modifier.width(12.dp))
            RadioButton(selected = gender == "Female", onClick = { gender = "Female" })
            Text("Female", modifier = Modifier.padding(start = 8.dp))
        }

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Height (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = waist,
            onValueChange = { waist = it },
            label = { Text("Waist circumference (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = hip,
            onValueChange = { hip = it },
            label = { Text("Hip circumference (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        val heightVal = height.toDoubleOrNull()
        val weightVal = weight.toDoubleOrNull()
        val waistVal = waist.toDoubleOrNull()
        val hipVal = hip.toDoubleOrNull()
        val bmiValue = if (heightVal != null && heightVal > 0 && weightVal != null) {
            weightVal / (heightVal / 100).pow(2)
        } else null
        val whrValue = if (waistVal != null && waistVal > 0 && hipVal != null && hipVal > 0) {
            waistVal / hipVal
        } else null

        val bmiCategory = when {
            bmiValue == null -> "Awaiting height and weight."
            bmiValue < 16 -> "Severe thinness"
            bmiValue < 17 -> "Moderate thinness"
            bmiValue < 18.5 -> "Mild thinness"
            bmiValue < 25 -> "Normal"
            bmiValue < 30 -> "Overweight"
            bmiValue < 35 -> "Obese class I"
            bmiValue < 40 -> "Obese class II"
            else -> "Obese class III"
        }
        val whrThreshold = if (gender == "Male") 0.9 else 0.85
        val whrInterpretation = when {
            whrValue == null -> "Waist and hip required."
            whrValue >= whrThreshold -> "High central obesity risk"
            else -> "Acceptable risk"
        }

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Anthropometry summary", style = MaterialTheme.typography.titleMedium)
                Text("BMI: ${bmiValue?.let { "%.1f".format(it) } ?: "--"} | $bmiCategory")
                Text("Waist-to-hip ratio: ${whrValue?.let { "%.2f".format(it) } ?: "--"} | $whrInterpretation")
                Text(
                    "Interpretation: ${if (bmiValue != null && bmiValue >= 25 || (whrValue != null && whrValue >= whrThreshold)) "Focus on lifestyle, physical activity, and glycemic control." else "Maintain balanced nutrition and routine follow-up."}"
                )
            }
        }
    }
}

@Composable
fun AUDITScreen(navController: NavController) {
    val responses = remember { mutableStateListOf<Float>().apply { repeat(auditQuestions.size) { add(0f) } } }

    ToolScaffold(
        title = "AUDIT Alcohol Screening",
        navController = navController,
        subtitle = "Identify hazardous alcohol use in clinical & community settings."
    ) {
        auditQuestions.forEachIndexed { index, question ->
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("${index + 1}. $question", style = MaterialTheme.typography.bodyLarge)
                Slider(
                    value = responses[index],
                    onValueChange = { responses[index] = it },
                    valueRange = 0f..4f,
                    steps = 3
                )
                Text("Score: ${responses[index].roundToInt()} / 4", style = MaterialTheme.typography.bodyMedium)
            }
        }
        val totalScore = responses.sumOf { it.roundToInt() }
        val interpretation = when {
            totalScore <= 7 -> "Low risk / responsible drinking."
            totalScore <= 15 -> "Moderate risk – brief intervention advised."
            totalScore <= 19 -> "High risk – offer counseling and monitor."
            else -> "Possible alcohol dependence – refer for specialty care."
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Total AUDIT score: $totalScore", style = MaterialTheme.typography.titleMedium)
                Text(interpretation, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun PHQ9AssessmentScreen(navController: NavController) {
    ToolScaffold(
        title = "PHQ-9 Depression Screening",
        navController = navController,
        subtitle = "Standard tool to track depressive symptoms over the last two weeks."
    ) {
        PHQ9Form()
    }
}
