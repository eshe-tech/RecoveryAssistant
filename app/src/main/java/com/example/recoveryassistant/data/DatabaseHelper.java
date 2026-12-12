package com.example.recoveryassistant.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "recovery_assistant.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_MANUFACTURERS = "manufacturers";
    public static final String TABLE_TOPICS = "topics";
    public static final String TABLE_GUIDES = "guides";
    public static final String TABLE_KEYWORDS = "keywords";

    // Common columns
    public static final String COLUMN_ID = "id";

    // Manufacturers columns
    public static final String COLUMN_MFR_NAME = "name";
    public static final String COLUMN_MFR_URL = "support_url";
    public static final String COLUMN_MFR_DESC = "description";

    // Topics columns
    public static final String COLUMN_TOPIC_TITLE = "title";
    public static final String COLUMN_TOPIC_TYPE = "credential_type";
    public static final String COLUMN_TOPIC_DESC = "description";

    // Guides columns
    public static final String COLUMN_GUIDE_MFR_ID = "manufacturer_id";
    public static final String COLUMN_GUIDE_TOPIC_ID = "topic_id";
    public static final String COLUMN_GUIDE_TITLE = "title";
    public static final String COLUMN_GUIDE_SUMMARY = "summary";
    public static final String COLUMN_GUIDE_STEPS = "steps";
    public static final String COLUMN_GUIDE_WARNING = "warning";
    public static final String COLUMN_GUIDE_SOURCE_URL = "source_url";
    public static final String COLUMN_GUIDE_REVIEWED_ON = "reviewed_on";

    // Keywords columns
    public static final String COLUMN_KW_GUIDE_ID = "guide_id";
    public static final String COLUMN_KW_KEYWORD = "keyword";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createMfrTable = "CREATE TABLE " + TABLE_MANUFACTURERS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_MFR_NAME + " TEXT NOT NULL, " +
                COLUMN_MFR_URL + " TEXT NOT NULL, " +
                COLUMN_MFR_DESC + " TEXT);";

        String createTopicsTable = "CREATE TABLE " + TABLE_TOPICS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TOPIC_TITLE + " TEXT NOT NULL, " +
                COLUMN_TOPIC_TYPE + " TEXT NOT NULL, " +
                COLUMN_TOPIC_DESC + " TEXT);";

        String createGuidesTable = "CREATE TABLE " + TABLE_GUIDES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_GUIDE_MFR_ID + " INTEGER NOT NULL, " +
                COLUMN_GUIDE_TOPIC_ID + " INTEGER NOT NULL, " +
                COLUMN_GUIDE_TITLE + " TEXT NOT NULL, " +
                COLUMN_GUIDE_SUMMARY + " TEXT NOT NULL, " +
                COLUMN_GUIDE_STEPS + " TEXT NOT NULL, " +
                COLUMN_GUIDE_WARNING + " TEXT, " +
                COLUMN_GUIDE_SOURCE_URL + " TEXT NOT NULL, " +
                COLUMN_GUIDE_REVIEWED_ON + " TEXT NOT NULL, " +
                "FOREIGN KEY(" + COLUMN_GUIDE_MFR_ID + ") REFERENCES " + TABLE_MANUFACTURERS + "(" + COLUMN_ID + "), " +
                "FOREIGN KEY(" + COLUMN_GUIDE_TOPIC_ID + ") REFERENCES " + TABLE_TOPICS + "(" + COLUMN_ID + "));";

        String createKeywordsTable = "CREATE TABLE " + TABLE_KEYWORDS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_KW_GUIDE_ID + " INTEGER NOT NULL, " +
                COLUMN_KW_KEYWORD + " TEXT NOT NULL, " +
                "FOREIGN KEY(" + COLUMN_KW_GUIDE_ID + ") REFERENCES " + TABLE_GUIDES + "(" + COLUMN_ID + "));";

        db.execSQL(createMfrTable);
        db.execSQL(createTopicsTable);
        db.execSQL(createGuidesTable);
        db.execSQL(createKeywordsTable);

        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KEYWORDS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GUIDES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TOPICS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MANUFACTURERS);
        onCreate(db);
    }

    private void seedData(SQLiteDatabase db) {
        // Insert Manufacturers
        long mfrSamsung = insertManufacturer(db, "Samsung", "https://www.samsung.com/support/", "Samsung Galaxy smartphones and tablets running One UI / Android");
        long mfrGoogle = insertManufacturer(db, "Google Pixel", "https://support.google.com/pixelphone/", "Google Pixel devices running stock Android");
        long mfrXiaomi = insertManufacturer(db, "Xiaomi / Redmi", "https://www.mi.com/global/support/", "Xiaomi, Redmi, and POCO devices running MIUI / HyperOS");
        long mfrMotorola = insertManufacturer(db, "Motorola", "https://en-us.support.motorola.com/", "Motorola Moto G, Edge, and Razr smartphones");
        long mfrOnePlus = insertManufacturer(db, "OnePlus", "https://www.oneplus.com/support", "OnePlus smartphones running OxygenOS");
        long mfrGeneral = insertManufacturer(db, "General / Not Sure", "https://support.google.com/android", "General guidance applicable across standard Android devices");

        // Insert Topics
        long topicPattern = insertTopic(db, "Forgotten Pattern", "PATTERN", "Recovery instructions when you have forgotten your lock screen pattern");
        long topicPin = insertTopic(db, "Forgotten PIN", "PIN", "Recovery options for forgotten numeric lock screen PINs");
        long topicPassword = insertTopic(db, "Forgotten Password", "PASSWORD", "Steps for forgotten alphanumeric screen lock passwords");
        long topicGeneral = insertTopic(db, "General Lockout & FRP", "GENERAL", "Factory Reset Protection, Google Account recovery, and data loss prevention");

        // --- Samsung Guides ---
        long g1 = insertGuide(db, mfrSamsung, topicPattern,
                "Samsung SmartThings Find / Remote Unlock",
                "Official remote unlock method for Samsung devices linked to a Samsung Account.",
                "1. On a computer or secondary device, visit smartthingsfind.samsung.com.\n" +
                        "2. Log in using the Samsung Account credentials previously registered on the locked phone.\n" +
                        "3. Select your locked device from the device list.\n" +
                        "4. Click 'Unlock' on the side panel.\n" +
                        "5. Confirm your Samsung Account password when prompted.\n" +
                        "6. The screen lock (Pattern/PIN/Password) will be reset remotely without erasing your local data.",
                "Remote Unlock must have been enabled in Samsung Account settings before the lockout occurred. The locked device must be turned on and connected to Wi-Fi or cellular data.",
                "https://www.samsung.com/support/", "2025-01-15");
        addKeywords(db, g1, "samsung", "pattern", "smartthings", "find my mobile", "remote unlock", "galaxy");

        long g2 = insertGuide(db, mfrSamsung, topicPin,
                "Samsung Recovery Mode & Factory Reset Procedure",
                "Resetting a locked Samsung Galaxy phone via Hardware Recovery Mode.",
                "1. Turn off your device completely. (Connect via USB cable to a PC if required on newer One UI versions).\n" +
                        "2. Press and hold Volume Up + Power button simultaneously until the Samsung logo appears.\n" +
                        "3. Release buttons when the Android Recovery screen appears.\n" +
                        "4. Use Volume buttons to navigate down to 'Wipe data / factory reset'.\n" +
                        "5. Press Power button to select.\n" +
                        "6. Choose 'Factory data reset' and confirm.\n" +
                        "7. Select 'Reboot system now' once wiping is complete.",
                "WARNING: A factory reset will permanently erase all local photos, contacts, and messages. You will need your previously registered Google or Samsung Account credentials to bypass Factory Reset Protection (FRP) during initial setup.",
                "https://www.samsung.com/support/", "2025-01-15");
        addKeywords(db, g2, "samsung", "pin", "recovery mode", "factory reset", "wipe data", "one ui");

        // --- Google Pixel Guides ---
        long g3 = insertGuide(db, mfrGoogle, topicPin,
                "Google Pixel Find My Device & Lockscreen Recovery",
                "Using Google's official Find My Device portal for Pixel smartphones.",
                "1. Go to google.com/android/find on a web browser.\n" +
                        "2. Sign in with the primary Google Account added to the Pixel device.\n" +
                        "3. Select the locked Pixel device.\n" +
                        "4. If supported by your Android version, use 'Secure device' or view instructions.\n" +
                        "5. If credentials cannot be recovered, select 'Erase device' to perform a remote reset.",
                "Erasing your device removes all data stored in internal memory. Photos and contacts synchronized to your Google Account remain safe in the cloud.",
                "https://support.google.com/pixelphone/", "2025-02-01");
        addKeywords(db, g3, "google", "pixel", "pin", "find my device", "erase device", "android");

        long g4 = insertGuide(db, mfrGoogle, topicPassword,
                "Pixel Hardware Reset via Recovery Menu",
                "Performing an authorized hardware reset when Pixel screen password is forgotten.",
                "1. Turn off the Pixel phone.\n" +
                        "2. Press and hold Power + Volume Down until Fastboot mode appears.\n" +
                        "3. Use Volume keys to highlight 'Recovery Mode' and press Power.\n" +
                        "4. When 'No command' screen appears, hold Power and press Volume Up once.\n" +
                        "5. Select 'Wipe data/factory reset' and confirm.\n" +
                        "6. Reboot device and sign in with the original Google Account.",
                "Factory Reset Protection (FRP) will require entering your original Google Account email and password after startup.",
                "https://support.google.com/pixelphone/", "2025-02-01");
        addKeywords(db, g4, "google", "pixel", "password", "recovery mode", "frp", "hardware reset");

        // --- Xiaomi / Redmi Guides ---
        long g5 = insertGuide(db, mfrXiaomi, topicPattern,
                "Mi Account Lock & Password Recovery for Xiaomi Devices",
                "Recovering access on MIUI/HyperOS using your Mi Account.",
                "1. Visit i.mi.com on a secondary device.\n" +
                        "2. Sign in using your Xiaomi / Mi Account ID.\n" +
                        "3. If your device is connected to internet, locate it on the map.\n" +
                        "4. Use Mi Cloud backup options to ensure data is synced.\n" +
                        "5. If locked out, follow official Xiaomi service support for hardware flashing or factory reset.",
                "Do not attempt downloading unauthorized root/unlock software from third-party websites as it may install malware or brick the phone.",
                "https://www.mi.com/global/support/", "2025-01-20");
        addKeywords(db, g5, "xiaomi", "redmi", "poco", "miui", "hyperos", "pattern", "mi account");

        // --- Motorola Guides ---
        long g6 = insertGuide(db, mfrMotorola, topicPin,
                "Motorola Rescue and Smart Assistant (RSA)",
                "Using Motorola's official RSA software for software restoration.",
                "1. On a Windows PC, download 'Rescue and Smart Assistant' from official Motorola support.\n" +
                        "2. Install and launch the RSA tool.\n" +
                        "3. Log in with your Lenovo / Motorola account.\n" +
                        "4. Select 'Rescue' mode and follow on-screen instructions to connect phone in Fastboot mode.\n" +
                        "5. The tool will re-flash official stock firmware and reset the screen lock.",
                "Requires a Windows PC and official USB cable. All user data on phone storage will be cleared. Google Account credentials required post-reset.",
                "https://en-us.support.motorola.com/", "2025-01-10");
        addKeywords(db, g6, "motorola", "moto", "pin", "rsa", "rescue and smart assistant", "fastboot");

        // --- OnePlus Guides ---
        long g7 = insertGuide(db, mfrOnePlus, topicPassword,
                "OnePlus Hardware Recovery & Official Support",
                "Handling forgotten screen passwords on OxygenOS devices.",
                "1. Power off your OnePlus phone.\n" +
                        "2. Press and hold Volume Down + Power button until the OnePlus logo appears.\n" +
                        "3. Select your language.\n" +
                        "4. Tap 'Wipe data and cache' -> 'Format data'.\n" +
                        "5. Enter the verification code shown on screen and confirm format.\n" +
                        "6. Reboot device.",
                "All device storage will be erased. Ensure you remember the Google account registered on the device before executing format.",
                "https://www.oneplus.com/support", "2025-01-25");
        addKeywords(db, g7, "oneplus", "oxygenos", "password", "format data", "recovery");

        // --- General / All Android Guides ---
        long g8 = insertGuide(db, mfrGeneral, topicGeneral,
                "Understanding Android Factory Reset Protection (FRP)",
                "Essential facts on security locks and Google account verification.",
                "1. FRP is a built-in Android security feature (Android 5.1+).\n" +
                        "2. When a device is factory reset without unlocking first, FRP requires the original Google Account credentials.\n" +
                        "3. If you forgot your Google Account password, reset it at accounts.google.com FIRST before resetting the phone.\n" +
                        "4. Note: Resetting Google password may trigger a 24-hour security delay before phone setup unlocks.\n" +
                        "5. Never share your Google password with unknown repair technicians.",
                "IMPORTANT: FRP prevents unauthorized users from using your stolen or lost phone. Always recover your account password official channels first.",
                "https://support.google.com/android", "2025-02-05");
        addKeywords(db, g8, "frp", "google account", "factory reset protection", "security", "general", "lockout");

        long g9 = insertGuide(db, mfrGeneral, topicPattern,
                "General Advice for Forgotten Lock Patterns & Backup Data",
                "Step-by-step guidance before making drastic reset decisions.",
                "1. Verify if photos and contacts are backed up on Google Photos / Contacts at photos.google.com and contacts.google.com.\n" +
                        "2. Check if a paired smartwatch or trusted Bluetooth device allows smart lock access.\n" +
                        "3. If using Android 4.4 or older, look for the 'Forgot Pattern?' button after 5 incorrect attempts.\n" +
                        "4. For modern Android versions, official account recovery or factory reset are the only legitimate paths.\n" +
                        "5. Contact your device manufacturer's authorized service center with proof of purchase.",
                "Avoid third-party software claiming to unlock patterns without data loss; these tools are often scams or security risks.",
                "https://support.google.com/android", "2025-02-05");
        addKeywords(db, g9, "general", "pattern", "backup", "smart lock", "google photos", "contacts");
    }

    private long insertManufacturer(SQLiteDatabase db, String name, String url, String desc) {
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_MFR_NAME, name);
        cv.put(COLUMN_MFR_URL, url);
        cv.put(COLUMN_MFR_DESC, desc);
        return db.insert(TABLE_MANUFACTURERS, null, cv);
    }

    private long insertTopic(SQLiteDatabase db, String title, String type, String desc) {
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_TOPIC_TITLE, title);
        cv.put(COLUMN_TOPIC_TYPE, type);
        cv.put(COLUMN_TOPIC_DESC, desc);
        return db.insert(TABLE_TOPICS, null, cv);
    }

    private long insertGuide(SQLiteDatabase db, long mfrId, long topicId, String title,
                             String summary, String steps, String warning, String sourceUrl, String reviewedOn) {
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_GUIDE_MFR_ID, mfrId);
        cv.put(COLUMN_GUIDE_TOPIC_ID, topicId);
        cv.put(COLUMN_GUIDE_TITLE, title);
        cv.put(COLUMN_GUIDE_SUMMARY, summary);
        cv.put(COLUMN_GUIDE_STEPS, steps);
        cv.put(COLUMN_GUIDE_WARNING, warning);
        cv.put(COLUMN_GUIDE_SOURCE_URL, sourceUrl);
        cv.put(COLUMN_GUIDE_REVIEWED_ON, reviewedOn);
        return db.insert(TABLE_GUIDES, null, cv);
    }

    private void addKeywords(SQLiteDatabase db, long guideId, String... keywords) {
        for (String kw : keywords) {
            ContentValues cv = new ContentValues();
            cv.put(COLUMN_KW_GUIDE_ID, guideId);
            cv.put(COLUMN_KW_KEYWORD, kw.toLowerCase().trim());
            db.insert(TABLE_KEYWORDS, null, cv);
        }
    }
}
