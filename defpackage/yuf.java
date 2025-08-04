package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yuf {
    public static final yuf X;
    public static final yuf Y;
    public static final /* synthetic */ yuf[] Z;
    public static final yuf c;
    public static final yuf o;
    public static final /* synthetic */ pz4 w0;
    public final char a;
    public final char b;

    static {
        yuf yufVar = new yuf("OBJ", 0, '{', '}');
        c = yufVar;
        yuf yufVar2 = new yuf("LIST", 1, '[', ']');
        o = yufVar2;
        yuf yufVar3 = new yuf("MAP", 2, '{', '}');
        X = yufVar3;
        yuf yufVar4 = new yuf("POLY_OBJ", 3, '[', ']');
        Y = yufVar4;
        yuf[] yufVarArr = {yufVar, yufVar2, yufVar3, yufVar4};
        Z = yufVarArr;
        w0 = new pz4(yufVarArr);
    }

    public yuf(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static yuf valueOf(String str) {
        return (yuf) Enum.valueOf(yuf.class, str);
    }

    public static yuf[] values() {
        return (yuf[]) Z.clone();
    }
}
