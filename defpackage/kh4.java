package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class kh4 implements Executor {
    public static final kh4 a;
    public static final /* synthetic */ kh4[] b;

    static {
        kh4 kh4Var = new kh4("INSTANCE", 0);
        a = kh4Var;
        b = new kh4[]{kh4Var};
    }

    public static kh4 valueOf(String str) {
        return (kh4) Enum.valueOf(kh4.class, str);
    }

    public static kh4[] values() {
        return (kh4[]) b.clone();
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
