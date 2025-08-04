package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jh4 implements Executor {
    public static final jh4 a;
    public static final /* synthetic */ jh4[] b;

    static {
        jh4 jh4Var = new jh4("INSTANCE", 0);
        a = jh4Var;
        b = new jh4[]{jh4Var};
    }

    public static jh4 valueOf(String str) {
        return (jh4) Enum.valueOf(jh4.class, str);
    }

    public static jh4[] values() {
        return (jh4[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
