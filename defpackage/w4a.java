package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public final class w4a {
    public final /* synthetic */ int a;
    public final long b;
    public final long c;
    public final /* synthetic */ x4a d;

    public w4a(x4a x4aVar, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.d = x4aVar;
                zb8 zb8Var = x4aVar.a;
                this.b = zb8Var.o;
                this.c = zb8Var.c;
                break;
            default:
                this.d = x4aVar;
                zb8 zb8Var2 = x4aVar.a;
                this.b = zb8Var2.o;
                this.c = zb8Var2.c;
                break;
        }
    }

    public final long a() {
        switch (this.a) {
        }
        return this.b;
    }

    public final long b() {
        switch (this.a) {
        }
        return this.c;
    }

    public final void c(ArrayList arrayList) {
        switch (this.a) {
            case 0:
                ((u16) this.d.a.X).invoke(arrayList);
                break;
            default:
                ((u16) this.d.a.X).invoke(arrayList);
                break;
        }
    }

    public final void d(Collection collection) {
        switch (this.a) {
            case 0:
                ((u16) this.d.a.Y).invoke(collection);
                break;
            default:
                ((u16) this.d.a.Y).invoke(collection);
                break;
        }
    }
}
