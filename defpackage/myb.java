package defpackage;

/* loaded from: classes2.dex */
public final class myb extends nyb {
    public final long a;
    public final long b;
    public final float c;

    public myb(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof myb)) {
            return false;
        }
        myb mybVar = (myb) obj;
        return this.a == mybVar.a && this.b == mybVar.b && Float.compare(this.c, mybVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + sxe.m(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Uploading(messageId=" + this.a + ", totalBytes=" + this.b + ", progress=" + this.c + ")";
    }
}
