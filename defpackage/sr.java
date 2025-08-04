package defpackage;

import java.util.ArrayList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class sr implements q3e, j26 {
    public static final sr a;
    public static final /* synthetic */ sr[] b;

    static {
        sr srVar = new sr("INSTANCE", 0);
        a = srVar;
        b = new sr[]{srVar};
    }

    public static sr valueOf(String str) {
        return (sr) Enum.valueOf(sr.class, str);
    }

    public static sr[] values() {
        return (sr[]) b.clone();
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        return new ArrayList();
    }

    @Override // defpackage.q3e
    public final Object get() {
        return new ArrayList();
    }
}
