package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jxc {
    public static final jxc a;
    public static final jxc b;
    public static final jxc c;
    public static final /* synthetic */ jxc[] o;

    static {
        jxc jxcVar = new jxc("HideKeyboard", 0);
        a = jxcVar;
        jxc jxcVar2 = new jxc("SendMessage", 1);
        b = jxcVar2;
        jxc jxcVar3 = new jxc("SendMessageWithDisabling", 2);
        c = jxcVar3;
        o = new jxc[]{jxcVar, jxcVar2, jxcVar3};
    }

    public static jxc valueOf(String str) {
        return (jxc) Enum.valueOf(jxc.class, str);
    }

    public static jxc[] values() {
        return (jxc[]) o.clone();
    }
}
