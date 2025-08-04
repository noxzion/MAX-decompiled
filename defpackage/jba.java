package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class jba {
    public static final jba X;
    public static final /* synthetic */ jba[] Y;
    public static final jba a;
    public static final jba b;
    public static final jba c;
    public static final jba o;

    static {
        jba jbaVar = new jba("TIMEOUT", 0);
        a = jbaVar;
        jba jbaVar2 = new jba("SWIPE", 1);
        b = jbaVar2;
        jba jbaVar3 = new jba("MANUAL", 2);
        c = jbaVar3;
        jba jbaVar4 = new jba("ROOT_VIEW_DETACHED", 3);
        o = jbaVar4;
        jba jbaVar5 = new jba("RIGHT_ELEMENT_CLICK", 4);
        X = jbaVar5;
        Y = new jba[]{jbaVar, jbaVar2, jbaVar3, jbaVar4, jbaVar5};
    }

    public static jba valueOf(String str) {
        return (jba) Enum.valueOf(jba.class, str);
    }

    public static jba[] values() {
        return (jba[]) Y.clone();
    }
}
