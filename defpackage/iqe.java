package defpackage;

/* loaded from: classes.dex */
public final class iqe {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public iqe(String str, int i, int i2, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    public final wx a() {
        wx wxVar = new wx();
        wxVar.a = this.a;
        wxVar.c = this.b;
        wxVar.o = this.c;
        wxVar.b = this.d;
        return wxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqe)) {
            return false;
        }
        iqe iqeVar = (iqe) obj;
        return this.a == iqeVar.a && oze.a(this.b, iqeVar.b) && oze.a(this.c, iqeVar.c) && this.d == iqeVar.d;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationRequest{outputHeight=");
        sb.append(this.a);
        sb.append(", audioMimeType='");
        sb.append(this.b);
        sb.append("', videoMimeType='");
        sb.append(this.c);
        sb.append("', hdrMode=");
        return hr1.h(sb, this.d, '}');
    }
}
