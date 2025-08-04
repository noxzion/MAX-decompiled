package defpackage;

/* loaded from: classes2.dex */
public final class qxe {
    public final String a;
    public final long b;

    public qxe(pxe pxeVar) {
        this.a = pxeVar.a;
        this.b = pxeVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UploadResult{token='");
        sb.append(r1g.v(this.a));
        sb.append("', attachId=");
        return m4b.i(sb, this.b, '}');
    }
}
