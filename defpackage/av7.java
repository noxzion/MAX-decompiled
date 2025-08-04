package defpackage;

/* loaded from: classes2.dex */
public final class av7 {
    public final dm7 a;
    public final long b;
    public final long c;
    public final ev7 d;
    public final String e;
    public final String f;
    public final float g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final boolean k;
    public final String l;

    public av7(zu7 zu7Var) {
        this.a = zu7Var.a;
        this.b = zu7Var.b;
        this.c = zu7Var.c;
        this.d = zu7Var.d;
        this.e = zu7Var.e;
        this.f = zu7Var.f;
        this.g = zu7Var.g;
        this.h = zu7Var.h;
        this.i = zu7Var.i;
        this.j = zu7Var.j;
        this.k = zu7Var.k;
        this.l = zu7Var.l;
    }

    public final zu7 a() {
        zu7 zu7Var = new zu7(this.a);
        zu7Var.b = this.b;
        zu7Var.c = this.c;
        zu7Var.d = this.d;
        zu7Var.e = this.e;
        zu7Var.f = this.f;
        zu7Var.g = this.g;
        zu7Var.h = this.h;
        zu7Var.i = this.i;
        zu7Var.j = this.j;
        zu7Var.k = this.k;
        zu7Var.l = this.l;
        return zu7Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarkerData{location=");
        sb.append(this.a);
        sb.append(", contactId=");
        sb.append(this.b);
        sb.append(", messageId=");
        sb.append(this.c);
        sb.append(", markerWeight=");
        sb.append(this.d);
        sb.append(", title='");
        sb.append(this.e);
        sb.append("', address='");
        sb.append(this.f);
        sb.append("', distance=");
        sb.append(this.g);
        sb.append(", live=");
        sb.append(this.h);
        sb.append(", decoding=");
        sb.append(this.i);
        sb.append(", date=");
        sb.append(this.j);
        sb.append(", active=");
        sb.append(this.k);
        sb.append(", deviceId='");
        return wn6.l(sb, this.l, "'}");
    }
}
