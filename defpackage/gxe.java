package defpackage;

import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final /* synthetic */ class gxe implements j26, v1b {
    public final /* synthetic */ int a;
    public final /* synthetic */ hxe b;

    public /* synthetic */ gxe(hxe hxeVar, int i) {
        this.a = i;
        this.b = hxeVar;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                ys8 ys8Var = (ys8) obj;
                hxe hxeVar = this.b;
                hxeVar.getClass();
                return ys8Var.d == 2 ? ((gt3) hxeVar.d.get()).a(ys8Var) : ms9.m(ys8Var);
            case 1:
                this.b.getClass();
                return hxe.b((ys8) obj);
            default:
                wve wveVar = (wve) obj;
                hxe hxeVar2 = this.b;
                hxeVar2.getClass();
                if (sxe.b(wveVar.a.c) && wveVar.a()) {
                    return new au9(hxeVar2.b.a(wveVar.h.a).n(), new bwe(wveVar, 3), 3);
                }
                return ms9.m(new bt8(wveVar, null));
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        Throwable th = (Throwable) obj;
        this.b.getClass();
        return (th instanceof TamErrorException) && "invalid.token".equals(((TamErrorException) th).a.b);
    }
}
