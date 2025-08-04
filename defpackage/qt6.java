package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class qt6 {
    public static final qt6 X;
    public static final qt6 Y;
    public static final qt6 Z;
    public static final qt6 b;
    public static final qt6 c;
    public static final qt6 o;
    public static final qt6 w0;
    public static final qt6 x0;
    public static final /* synthetic */ qt6[] y0;
    public static final /* synthetic */ pz4 z0;
    public final String a;

    static {
        qt6 qt6Var = new qt6("SEND_5_MESSAGES", 0, "messageSent");
        b = qt6Var;
        qt6 qt6Var2 = new qt6("CREATE_FOLDER", 1, "folderCreated");
        c = qt6Var2;
        qt6 qt6Var3 = new qt6("SEND_AUDIO_MESSAGE", 2, "voiceMessageSent");
        o = qt6Var3;
        qt6 qt6Var4 = new qt6("ADD_2_REACTIONS", 3, "reactionSet");
        X = qt6Var4;
        qt6 qt6Var5 = new qt6("SEND_3_STICKERS", 4, "stickerSent");
        Y = qt6Var5;
        qt6 qt6Var6 = new qt6("CREATE_2_GROUP_CHATS", 5, "groupChatCreated");
        Z = qt6Var6;
        qt6 qt6Var7 = new qt6("MADE_2_PIN", 6, "pinMade");
        w0 = qt6Var7;
        qt6 qt6Var8 = new qt6("PARTICIPATED_IN_CALL", 7, "callMade");
        x0 = qt6Var8;
        qt6[] qt6VarArr = {qt6Var, qt6Var2, qt6Var3, qt6Var4, qt6Var5, qt6Var6, qt6Var7, qt6Var8};
        y0 = qt6VarArr;
        z0 = new pz4(qt6VarArr);
    }

    public qt6(String str, int i, String str2) {
        this.a = str2;
    }

    public static qt6 valueOf(String str) {
        return (qt6) Enum.valueOf(qt6.class, str);
    }

    public static qt6[] values() {
        return (qt6[]) y0.clone();
    }
}
