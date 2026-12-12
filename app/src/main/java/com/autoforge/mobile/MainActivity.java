package com.autoforge.mobile;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(15, 15, 17);
    private static final int PANEL = Color.rgb(29, 29, 33);
    private static final int RED = Color.rgb(229, 57, 53);
    private static final int WHITE = Color.rgb(248, 248, 250);
    private static final int MUTED = Color.rgb(170, 170, 180);
    private static final int AMBER = Color.rgb(255, 183, 77);
    private static final String PREFS = "autoforge_local_data";
    private static final String LOG_KEY = "maintenance_entries";

    private LinearLayout content;
    private SharedPreferences preferences;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        preferences = getSharedPreferences(PREFS, MODE_PRIVATE);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        showHome();
    }

    private void showHome() {
        beginPage("ورشة فورد", "مركز معلومات وصيانة لسيارتك");
        LinearLayout vehicle = panel();
        vehicle.setBackground(round(Color.rgb(39, 20, 22), 18, RED, 1));
        vehicle.addView(text("السيارة المحددة", 13, RED, true));
        gap(vehicle, 8);
        vehicle.addView(text("Ford Focus Sedan 2008", 21, WHITE, true));
        gap(vehicle, 4);
        vehicle.addView(text("1.6L  •  أوتوماتيك", 14, MUTED, false));
        gap(vehicle, 10);
        vehicle.addView(text("رقم الهيكل: غير مضمن في المصدر العام", 12, MUTED, false));
        gap(vehicle, 12);
        Button profile = button("عرض ملف السيارة");
        profile.setOnClickListener(v -> showVehicle());
        vehicle.addView(profile);
        content.addView(vehicle);
        gap(content, 18);

        content.addView(text("ماذا تريد أن تفعل؟", 20, WHITE, true));
        gap(content, 10);
        addActionCard("⚠", "تشخيص الأعطال", "افهم التحذيرات وسجّل أكواد الفحص.", () -> showDiagnostics());
        addActionCard("▤", "سجل الصيانة", "احتفظ بتاريخ الإصلاحات والقراءات محلياً.", () -> showMaintenanceLog());
        addActionCard("⚙", "أنظمة السيارة", "تصفّح مجموعات السيارة ومناطق الفحص.", () -> showSystems());
        addActionCard("i", "مصادر وحدود المعلومات", "اعرف ما هو مؤكد وما يحتاج إلى تحقق.", () -> showEvidence());

        gap(content, 16);
        LinearLayout note = panel();
        note.addView(text("تنبيه مفتوح من لوحة العدادات", 14, AMBER, true));
        gap(note, 6);
        note.addView(text("Transmission malfunction", 18, WHITE, true));
        gap(note, 4);
        note.addView(text("لم تُقرأ أكواد وحدة القير بعد. لا تستبدل أي قطعة اعتماداً على الرسالة وحدها.", 13, MUTED, false));
        gap(note, 10);
        Button inspect = button("افتح خطوات فحص القير");
        inspect.setOnClickListener(v -> showTransmissionGuide());
        note.addView(inspect);
        content.addView(note);
        addFooter();
    }

    private void showVehicle() {
        beginPage("ملف السيارة", "الهوية المسجلة لهذا المشروع");
        addInfoCard("المركبة", "Ford Focus Sedan");
        addInfoCard("سنة الصنع", "2008");
        addInfoCard("المحرك", "1.6 لتر");
        addInfoCard("ناقل الحركة", "أوتوماتيكي — حسب بيانات المالك");
        addInfoCard("رقم الهيكل (VIN)", "لم يُضمّن في التطبيق المنشور حفاظاً على الخصوصية.");
        addSection("نطاق المطابقة",
                "هذا الملف يحدد السيارة المستهدفة، لكنه لا يثبت أن كل مخطط أو رقم قطعة في التطبيق مطابق لرقم الهيكل أو سوق السيارة. يلزم التحقق من كتالوج Ford ورقم الجزء قبل الشراء أو الفك.");
        addSection("معلومة مهمة",
                "لا توجد حالياً داخل التطبيق قاعدة بيانات مصنع مكتملة أو فهرسة VIN مباشرة. لا تعتبر هذه الصفحة بديلاً عن بيانات Ford الفنية.");
        addFooter();
    }

    private void showDiagnostics() {
        beginPage("مركز التشخيص", "سجل العَرَض أولاً، ثم اقرأ الأكواد قبل تغيير القطع.");
        LinearLayout warning = panel();
        warning.setBackground(round(Color.rgb(43, 29, 17), 18, AMBER, 1));
        warning.addView(text("الرسالة الظاهرة في الصورة", 13, AMBER, true));
        gap(warning, 8);
        warning.addView(text("Transmission malfunction", 20, WHITE, true));
        gap(warning, 6);
        warning.addView(text("تعني أن نظام التحكم رصد خللاً متعلقاً بناقل الحركة. الرسالة وحدها لا تحدد هل السبب كهربائياً أم حساساً أم هيدروليكياً أم ميكانيكياً.", 14, MUTED, false));
        gap(warning, 12);
        Button details = button("عرض خطوات فحص القير");
        details.setOnClickListener(v -> showTransmissionGuide());
        warning.addView(details);
        content.addView(warning);
        gap(content, 14);

        content.addView(text("مؤشرات أخرى في الصورة", 18, WHITE, true));
        gap(content, 8);
        addSection("Check Engine",
                "يوجد تحذير مسجل في نظام إدارة المحرك أو الانبعاثات. يلزم قراءة كود PCM وعدم افتراض أنه سبب رسالة القير.");
        addSection("لمبة الزيت الحمراء",
                "إذا بقيت مضاءة والمحرك يعمل، أوقف المحرك فوراً ولا تواصل القيادة؛ هذه لمبة ضغط زيت المحرك وليست مؤشراً عادياً لمستوى الزيت. إذا كانت الصورة والسويتش مفتوح والمحرك متوقفاً، فقد تكون مضاءة طبيعياً قبل التشغيل.");
        addSection("لمبة البطارية والفرامل",
                "قد تظهر عدة لمبات عند فتح السويتش والمحرك متوقف. لا يمكن الحكم عليها من هذه الصورة وحدها؛ تحقق مما يبقى مضاءً بعد تشغيل المحرك، مع التعامل فوراً مع أي تحذير فرامل أو شحن فعلي.");
        gap(content, 14);

        content.addView(text("مسار الفحص الصحيح", 18, WHITE, true));
        gap(content, 8);
        addStep("1", "احفظ الأكواد أولاً", "استخدم جهازاً يستطيع قراءة وحدات Ford ذات الصلة، بما فيها PCM وTCM عند توفرها. احتفظ بالأكواد وبيانات Freeze Frame قبل مسح أي شيء.");
        addStep("2", "افحص التغذية الكهربائية", "اختبر حالة البطارية والشحن والأرضي والتوصيلات ذات الصلة. انخفاض الجهد أو انقطاع التوصيل قد يسبب رسائل متعددة.");
        addStep("3", "تحقق من العرض الفعلي", "دوّن هل يوجد تأخر تعشيق أو انزلاق أو تبديل عنيف أو فقدان حركة، وهل تظهر الرسالة عند التشغيل أم أثناء القيادة.");
        addStep("4", "لا تستبدل قطعاً بالتخمين", "لا تغيّر وحدة TCM أو الحساسات أو زيت القير قبل تفسير الأكواد والتحقق من مواصفات هذا الناقل وإجراء الفحص المناسب.");
        addFooter();
    }

    private void showTransmissionGuide() {
        beginPage("فحص Transmission malfunction", "إرشاد أولي آمن — ليس تشخيصاً نهائياً.");
        LinearLayout alert = panel();
        alert.setBackground(round(Color.rgb(43, 29, 17), 18, AMBER, 1));
        alert.addView(text("الأولوية: السلامة", 15, AMBER, true));
        gap(alert, 6);
        alert.addView(text("إذا فقدت السيارة الحركة، أو صار التعشيق عنيفاً، أو ظهر انزلاق واضح، أوقف القيادة واطلب سحب السيارة للفحص. وإذا أضاء تحذير ضغط زيت المحرك الأحمر والمحرك يعمل، أطفئ المحرك فوراً.", 14, WHITE, false));
        content.addView(alert);
        gap(content, 12);

        addSection("ماذا نعرف؟",
                "لوحة العدادات تعرض عبارة Transmission malfunction مع Check Engine. هذه قرينة على وجود عطل مسجل، لكنها لا تحدد الجزء التالف ولا تكفي للحكم على سلامة القير.");
        addSection("ما الذي نحتاجه؟",
                "الأكواد الرقمية كما قرأها جهاز الفحص، اسم الوحدة التي أصدرتها (PCM أو TCM)، وبيانات Freeze Frame، مع وصف سلوك السيارة وقت ظهور الرسالة.");
        addStep("1", "لا تمسح الأكواد", "صوّر شاشة جهاز الفحص وسجّل كل كود حرفياً قبل أي مسح أو فصل للبطارية.");
        addStep("2", "اقرأ أكثر من وحدة", "قد لا يكفي قارئ OBD عام يقرأ أكواد المحرك فقط. استخدم جهازاً يدعم تشخيص Ford وقراءة وحدة ناقل الحركة إذا كانت منفصلة ومتاحة.");
        addStep("3", "تحقق من الجهد والتوصيلات", "اطلب فحص البطارية والشحن ونقاط الأرضي والفيش والأسلاك بحثاً عن ارتخاء أو تآكل أو قطع. لا تفصل الفيش والمحرك يعمل.");
        addStep("4", "تحقق من الزيت بالطريقة الصحيحة", "نوع ناقل الحركة وإجراء فحص مستوى الزيت يجب أن يطابقا مواصفات السيارة الفعلية. لا تضف زيتاً عشوائياً ولا تستخدم زيتاً عاماً.");
        addStep("5", "شخّص بعد تفسير الأكواد", "يحدد الفني اختبار الحساس أو الدائرة أو الضغط أو الجزء الميكانيكي وفق الكود وإجراء Ford الصحيح؛ لا تستبدل TCM أو القير بالتخمين.");
        gap(content, 12);

        TextView reminder = text("لا توجد أكواد أعطال فعلية مرفقة حتى الآن. أدخل الأكواد بعد قراءتها في سجل الصيانة لتوثيقها.", 13, MUTED, false);
        content.addView(reminder);
        gap(content, 12);
        Button log = button("افتح سجل الصيانة وأضف نتيجة الفحص");
        log.setOnClickListener(v -> showMaintenanceLog());
        content.addView(log);
        addFooter();
    }

    private void showSystems() {
        beginPage("أنظمة السيارة", "فهرس أولي لمناطق الفحص — وليس مخطط مصنع.");
        addSection("المحرك وإدارته", "التشغيل، الإشعال، الوقود، الهواء، التبريد، التزييت، الحساسات، وأكواد PCM.");
        addSection("ناقل الحركة الأوتوماتيكي", "التعشيق، التحكم الإلكتروني، الحساسات، التوصيلات، ودائرة الزيت. المواصفات الدقيقة تحتاج مطابقة رمز الناقل.");
        addSection("الكهرباء والشحن", "البطارية، المولد، الفيوزات، المرحلات، نقاط الأرضي، الضفيرة، ووحدات التحكم.");
        addSection("الفرامل والثبات", "الفرامل الأساسية، ABS، حساسات العجلات، والتحذيرات المرتبطة بها.");
        addSection("التوجيه والتعليق", "التوجيه، المقصات، المساعدات، النوابض، والمحامل.");
        addSection("التبريد والتكييف", "الراديتر، المراوح، الثرموستات، الخراطيم، ومكونات التكييف.");
        addSection("الهيكل والمقصورة", "الأبواب، النوافذ، المقاعد، الإضاءة، العدادات، وأجزاء المقصورة.");
        addSection("حالة المحتوى",
                "الفهرس تنظيمي عام. المخططات الكهربائية، عزم الربط، أرقام القطع، وإجراءات الفك والتركيب الخاصة بسيارة 2008 لم تُعتمد بعد من وثائق المصنع.");
        addFooter();
    }

    private void showEvidence() {
        beginPage("المصادر وحدود المعلومات", "تمييز المعلومة المؤكدة من الاستنتاج.");
        addEvidenceCard("بيانات السيارة", "مقدمة من مالك السيارة: Focus Sedan 2008، محرك 1.6، ناقل أوتوماتيكي، ورقم الهيكل المسجل في ملف السيارة.", "بيانات المالك");
        addEvidenceCard("رسالة لوحة العدادات", "النص الظاهر في الصورة هو Transmission malfunction. الرسالة تشير إلى خلل اكتشفه نظام التحكم، ولا تحدد القطعة المسببة.", "قراءة الصورة + تفسير عام");
        addEvidenceCard("لمبة ضغط الزيت", "الرمز الأحمر الخاص بالزيت تحذير ضغط زيت المحرك. إذا استمر والمحرك يعمل، يجب إيقاف المحرك فوراً.", "تحذير سلامة عام");
        addEvidenceCard("بيانات المصنع", "لا توجد بعد داخل هذا الإصدار وثائق Ford المطابقة لرقم الهيكل والسوق ورمز ناقل الحركة. لذلك لا نعرض عزم ربط أو مخطط أسلاك أو رقم قطعة على أنه مؤكد.", "غير مدمج بعد");
        addEvidenceCard("أكواد الأعطال", "لم يتم توصيل قارئ OBD بالتطبيق ولم تُدخل أكواد فعلية. أي تحديد للسبب قبل قراءة الأكواد يظل احتمالاً فقط.", "بانتظار الفحص");
        addFooter();
    }

    private void showMaintenanceLog() {
        beginPage("سجل الصيانة", "تُحفظ السجلات على هذا الهاتف فقط.");
        Button add = button("+ إضافة سجل صيانة أو فحص");
        add.setOnClickListener(v -> showAddEntryDialog());
        content.addView(add);
        gap(content, 16);

        JSONArray entries = readEntries();
        if (entries.length() == 0) {
            LinearLayout empty = panel();
            empty.addView(text("لا توجد سجلات بعد", 17, WHITE, true));
            gap(empty, 6);
            empty.addView(text("أضف نتيجة فحص القير أو أي صيانة قمت بها لتكوين سجل زمني للسيارة.", 13, MUTED, false));
            content.addView(empty);
        } else {
            content.addView(text("السجلات المحفوظة: " + entries.length(), 17, WHITE, true));
            gap(content, 8);
            for (int i = entries.length() - 1; i >= 0; i--) {
                JSONObject item = entries.optJSONObject(i);
                if (item == null) continue;
                final int index = i;
                LinearLayout card = panel();
                card.addView(text(item.optString("title", "سجل صيانة"), 16, WHITE, true));
                gap(card, 5);
                card.addView(text(item.optString("date", "") + "  •  " + item.optString("odometer", "العداد غير مسجل") + " كم", 12, MUTED, false));
                String codes = item.optString("codes", "");
                if (!codes.isEmpty()) {
                    gap(card, 5);
                    card.addView(text("الأكواد: " + codes, 13, AMBER, true));
                }
                String details = item.optString("details", "");
                if (!details.isEmpty()) {
                    gap(card, 7);
                    card.addView(text(details, 13, MUTED, false));
                }
                gap(card, 8);
                TextView remove = text("حذف هذا السجل", 12, RED, true);
                remove.setOnClickListener(v -> confirmDeleteEntry(index));
                card.addView(remove);
                content.addView(card);
                gap(content, 10);
            }
        }
        addFooter();
    }

    private void showAddEntryDialog() {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(18), dp(8), dp(18), dp(4));

        EditText title = field("نوع العمل أو الفحص");
        EditText odometer = field("قراءة العداد بالكيلومتر (اختياري)");
        odometer.setInputType(InputType.TYPE_CLASS_NUMBER);
        EditText codes = field("أكواد الأعطال DTC (اختياري)");
        EditText details = field("التفاصيل والنتيجة (اختياري)");
        details.setMinLines(3);
        details.setGravity(Gravity.TOP | Gravity.RIGHT);
        form.addView(title);
        form.addView(odometer);
        form.addView(codes);
        form.addView(details);

        new AlertDialog.Builder(this)
                .setTitle("إضافة سجل")
                .setView(form)
                .setNegativeButton("إلغاء", null)
                .setPositiveButton("حفظ", (dialog, which) -> {
                    String heading = title.getText().toString().trim();
                    if (heading.isEmpty()) {
                        Toast.makeText(this, "اكتب نوع العمل أو الفحص أولاً", Toast.LENGTH_LONG).show();
                        return;
                    }
                    saveEntry(heading,
                            odometer.getText().toString().trim(),
                            codes.getText().toString().trim(),
                            details.getText().toString().trim());
                    showMaintenanceLog();
                })
                .show();
    }

    private void saveEntry(String title, String odometer, String codes, String details) {
        JSONArray entries = readEntries();
        JSONObject item = new JSONObject();
        try {
            item.put("title", title);
            item.put("date", new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date()));
            item.put("odometer", odometer);
            item.put("codes", codes);
            item.put("details", details);
            entries.put(item);
            preferences.edit().putString(LOG_KEY, entries.toString()).apply();
            Toast.makeText(this, "تم حفظ السجل على الهاتف", Toast.LENGTH_SHORT).show();
        } catch (JSONException e) {
            Toast.makeText(this, "تعذر حفظ السجل", Toast.LENGTH_LONG).show();
        }
    }

    private void confirmDeleteEntry(int index) {
        new AlertDialog.Builder(this)
                .setTitle("حذف السجل")
                .setMessage("هل تريد حذف هذا السجل من الهاتف؟")
                .setNegativeButton("إلغاء", null)
                .setPositiveButton("حذف", (dialog, which) -> {
                    JSONArray old = readEntries();
                    JSONArray updated = new JSONArray();
                    for (int i = 0; i < old.length(); i++) {
                        if (i != index) updated.put(old.opt(i));
                    }
                    preferences.edit().putString(LOG_KEY, updated.toString()).apply();
                    showMaintenanceLog();
                })
                .show();
    }

    private JSONArray readEntries() {
        String raw = preferences.getString(LOG_KEY, "[]");
        try {
            return new JSONArray(raw);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    private void beginPage(String title, String subtitle) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(18), dp(20), dp(28));
        scroll.addView(content);
        setContentView(scroll);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = text("AUTOFORGE", 13, RED, true);
        top.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        Button home = button("الرئيسية");
        home.setOnClickListener(v -> showHome());
        top.addView(home);
        content.addView(top);
        gap(content, 20);
        content.addView(text(title, 27, WHITE, true));
        gap(content, 5);
        content.addView(text(subtitle, 13, MUTED, false));
        gap(content, 18);
    }

    private void addActionCard(String icon, String title, String description, Runnable action) {
        LinearLayout card = panel();
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        TextView badge = text(icon, 22, RED, true);
        badge.setGravity(Gravity.CENTER);
        badge.setBackground(round(Color.rgb(47, 28, 30), 12));
        card.addView(badge, new LinearLayout.LayoutParams(dp(48), dp(48)));
        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        words.setPadding(dp(12), 0, dp(8), 0);
        words.addView(text(title, 16, WHITE, true));
        gap(words, 4);
        words.addView(text(description, 12, MUTED, false));
        card.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
        card.setOnClickListener(v -> action.run());
        content.addView(card);
        gap(content, 9);
    }

    private void addInfoCard(String title, String value) {
        LinearLayout card = panel();
        card.addView(text(title, 12, MUTED, false));
        gap(card, 5);
        card.addView(text(value, 17, WHITE, true));
        content.addView(card);
        gap(content, 8);
    }

    private void addSection(String title, String body) {
        LinearLayout card = panel();
        card.addView(text(title, 16, WHITE, true));
        gap(card, 6);
        card.addView(text(body, 13, MUTED, false));
        content.addView(card);
        gap(content, 9);
    }

    private void addEvidenceCard(String title, String body, String source) {
        LinearLayout card = panel();
        card.addView(text(title, 16, WHITE, true));
        gap(card, 6);
        card.addView(text(body, 13, MUTED, false));
        gap(card, 8);
        card.addView(text("التصنيف: " + source, 12, AMBER, true));
        content.addView(card);
        gap(content, 9);
    }

    private void addStep(String number, String title, String body) {
        LinearLayout card = panel();
        card.setOrientation(LinearLayout.HORIZONTAL);
        TextView marker = text(number, 18, RED, true);
        marker.setGravity(Gravity.CENTER);
        marker.setBackground(round(Color.rgb(47, 28, 30), 12));
        card.addView(marker, new LinearLayout.LayoutParams(dp(38), dp(38)));
        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        words.setPadding(dp(12), 0, 0, 0);
        words.addView(text(title, 15, WHITE, true));
        gap(words, 5);
        words.addView(text(body, 13, MUTED, false));
        card.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
        content.addView(card);
        gap(content, 9);
    }

    private void addFooter() {
        gap(content, 18);
        TextView footer = text("AUTOFORGE  •  0.2.0  •  يعمل دون اتصال", 11, MUTED, false);
        footer.setGravity(Gravity.CENTER);
        content.addView(footer);
    }

    private LinearLayout panel() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(15), dp(16), dp(15));
        box.setBackground(round(PANEL, 18));
        return box;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setBackground(round(RED, 12));
        b.setPadding(dp(10), dp(5), dp(10), dp(5));
        return b;
    }

    private EditText field(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextColor(WHITE);
        input.setHintTextColor(MUTED);
        input.setTextSize(14);
        input.setSingleLine(false);
        input.setPadding(dp(10), dp(8), dp(10), dp(8));
        input.setBackground(round(PANEL, 10));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(10);
        input.setLayoutParams(params);
        return input;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.RIGHT);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        t.setIncludeFontPadding(true);
        return t;
    }

    private GradientDrawable round(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(radius));
        return shape;
    }

    private GradientDrawable round(int color, int radius, int strokeColor, int strokeWidth) {
        GradientDrawable shape = round(color, radius);
        shape.setStroke(dp(strokeWidth), strokeColor);
        return shape;
    }

    private void gap(LinearLayout parent, int height) {
        View space = new View(this);
        parent.addView(space, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
