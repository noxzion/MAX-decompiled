package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x27 implements Iterator {
    public static final x27 a;
    public static final /* synthetic */ x27[] b;

    static {
        x27 x27Var = new x27("INSTANCE", 0);
        a = x27Var;
        b = new x27[]{x27Var};
    }

    public static x27 valueOf(String str) {
        return (x27) Enum.valueOf(x27.class, str);
    }

    public static x27[] values() {
        return (x27[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
