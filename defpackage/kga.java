package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public abstract class kga implements Comparator {
    public static kga a(Comparator comparator) {
        return comparator instanceof kga ? (kga) comparator : new c63(comparator);
    }

    public kga b() {
        return new ycc(this);
    }
}
