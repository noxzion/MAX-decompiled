package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class uld {
    public static final uld X;
    public static final uld Y;
    public static final uld Z;
    public static final g02 b;
    public static final uld c;
    public static final uld o;
    public static final /* synthetic */ uld[] w0;
    public static final /* synthetic */ pz4 x0;
    public final int a;

    static {
        uld uldVar = new uld("DIALOG_USER_ID", 0, 1);
        c = uldVar;
        uld uldVar2 = new uld("DIALOG_BOT_ID", 1, 2);
        o = uldVar2;
        uld uldVar3 = new uld("CHAT_ID", 2, 3);
        X = uldVar3;
        uld uldVar4 = new uld("CHANNEL_ID", 3, 4);
        uld uldVar5 = new uld("FOLDER_ID", 4, 5);
        Y = uldVar5;
        uld uldVar6 = new uld("WEBAPP_ID", 5, 6);
        Z = uldVar6;
        uld[] uldVarArr = {uldVar, uldVar2, uldVar3, uldVar4, uldVar5, uldVar6};
        w0 = uldVarArr;
        x0 = new pz4(uldVarArr);
        b = new g02(17);
    }

    public uld(String str, int i, int i2) {
        this.a = i2;
    }

    public static uld valueOf(String str) {
        return (uld) Enum.valueOf(uld.class, str);
    }

    public static uld[] values() {
        return (uld[]) w0.clone();
    }
}
