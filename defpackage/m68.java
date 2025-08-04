package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m68 {
    public static final m68 X;
    public static final /* synthetic */ m68[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final ns7 a;
    public static final m68 b;
    public static final m68 c;
    public static final m68 o;

    static {
        m68 m68Var = new m68("UNKNOWN", 0);
        b = m68Var;
        m68 m68Var2 = new m68("AUDIO_MESSAGE", 1);
        c = m68Var2;
        m68 m68Var3 = new m68("AUDIO_DRAFT", 2);
        m68 m68Var4 = new m68("AUDIO_RECORD", 3);
        o = m68Var4;
        m68 m68Var5 = new m68("MUSIC_FILE", 4);
        X = m68Var5;
        m68[] m68VarArr = {m68Var, m68Var2, m68Var3, m68Var4, m68Var5};
        Y = m68VarArr;
        Z = new pz4(m68VarArr);
        a = new ns7(13);
    }

    public static m68 valueOf(String str) {
        return (m68) Enum.valueOf(m68.class, str);
    }

    public static m68[] values() {
        return (m68[]) Y.clone();
    }
}
