package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class sof implements kkf {
    public static final /* synthetic */ sof[] X;
    public static final /* synthetic */ pz4 Y;
    public static final ns7 o;
    public final String a;
    public final String b;
    public final Integer c = null;

    static {
        sof[] sofVarArr = {new sof("READY", 0, "WebAppReady", "ready"), new sof("CLOSE", 1, "WebAppClose", "close"), new sof("SETUP_BACK_BUTTON", 2, "WebAppSetupBackButton", "setup_back_button"), new sof("SETUP_CLOSING_BEHAVIOUR", 3, "WebAppSetupClosingBehavior", "setup_closing_behaviour"), new sof("ON_CLICK_BACK", 4, "WebAppBackButtonPressed", "back_button_pressed")};
        X = sofVarArr;
        Y = new pz4(sofVarArr);
        o = new ns7(19);
    }

    public sof(String str, int i, String str2, String str3) {
        this.a = str2;
        this.b = str3;
    }

    public static sof valueOf(String str) {
        return (sof) Enum.valueOf(sof.class, str);
    }

    public static sof[] values() {
        return (sof[]) X.clone();
    }

    @Override // defpackage.kkf
    public final Integer a() {
        return this.c;
    }

    @Override // defpackage.kkf
    public final String b() {
        return this.a;
    }

    @Override // defpackage.kkf
    public final String c() {
        return this.b;
    }
}
