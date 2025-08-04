package defpackage;

import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class bff {
    public static final bff X;
    public static final bff Y;
    public static final bff Z;
    public static final qr4 c;
    public static final bff o;
    public static final bff w0;
    public static final /* synthetic */ bff[] x0;
    public static final /* synthetic */ pz4 y0;
    public final String a;
    public final int b;

    static {
        bff bffVar = new bff("MONEY_BUTTON", 0, 1, "money_button");
        bff bffVar2 = new bff("START_BUTTON", 1, 2, "start_button");
        bff bffVar3 = new bff("URL", 2, 3, "url");
        o = bffVar3;
        bff bffVar4 = new bff("FOLDER", 3, 4, "folder");
        X = bffVar4;
        bff bffVar5 = new bff("INLINE_BUTTON", 4, 5, "inline_button");
        Y = bffVar5;
        bff bffVar6 = new bff("SETTINGS", 5, 6, "settings");
        bff bffVar7 = new bff("SETTINGS_PRIVACY", 6, 9, "settings_privacy");
        bff bffVar8 = new bff("SUPPORT_FROM_PRIVACY", 7, 1000, "support_from_privacy");
        bff bffVar9 = new bff("FROM_NOTIFICATION", 8, MultiFileUploader.MSG_TRY_UPLOAD_NEXT, "from_notification");
        Z = bffVar9;
        bff bffVar10 = new bff("FROM_SEARCH", 9, 1003, "from_search");
        w0 = bffVar10;
        bff[] bffVarArr = {bffVar, bffVar2, bffVar3, bffVar4, bffVar5, bffVar6, bffVar7, bffVar8, bffVar9, bffVar10};
        x0 = bffVarArr;
        y0 = new pz4(bffVarArr);
        c = new qr4(19);
    }

    public bff(String str, int i, int i2, String str2) {
        this.a = str2;
        this.b = i2;
    }

    public static bff valueOf(String str) {
        return (bff) Enum.valueOf(bff.class, str);
    }

    public static bff[] values() {
        return (bff[]) x0.clone();
    }
}
