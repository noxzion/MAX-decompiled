package defpackage;

/* loaded from: classes2.dex */
public final class y7f implements hhc {
    public final x7f a;

    public y7f(x7f x7fVar) {
        this.a = x7fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y7f) && hhd.f(this.a, ((y7f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "VideoQualityUpdateNotification(videoQuality=" + this.a + ")";
    }
}
