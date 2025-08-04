package defpackage;

/* loaded from: classes2.dex */
public abstract class ofd {
    public final boolean direct;
    public final String message;

    public ofd(String str, boolean z) {
        this.message = str;
        this.direct = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ofd ofdVar = (ofd) obj;
        if (this.direct != ofdVar.direct) {
            return false;
        }
        return this.message.equals(ofdVar.message);
    }

    public int hashCode() {
        return (this.message.hashCode() * 31) + (this.direct ? 1 : 0);
    }
}
