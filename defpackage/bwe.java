package defpackage;

import java.util.ArrayList;
import one.me.sdk.transfer.domain.UploadException;

/* loaded from: classes2.dex */
public final /* synthetic */ class bwe implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wve b;

    public /* synthetic */ bwe(wve wveVar, int i) {
        this.a = i;
        this.b = wveVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        wve wveVar = this.b;
        switch (this.a) {
            case 0:
                udd.t("ewe", "putUploadInRepository: failed, upload=%s", wveVar, (Throwable) obj);
                break;
            default:
                m00 m00Var = (m00) obj;
                m00Var.i = g10.X;
                fwe fweVar = wveVar.a;
                m00Var.m = fweVar.a;
                m00Var.u = fweVar.b;
                m00Var.k = wveVar.e;
                m00Var.o = wveVar.f;
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        pxe pxeVar;
        switch (this.a) {
            case 1:
                lbe lbeVar = (lbe) obj;
                boolean z = lbeVar instanceof x8f;
                wve wveVar = this.b;
                if (z) {
                    ArrayList arrayList = ((x8f) lbeVar).c;
                    y8f y8fVar = (y8f) (arrayList != null ? o23.s0(arrayList) : hw4.a).get(0);
                    vve vveVarB = wveVar.b();
                    vveVarB.d = y8fVar.a;
                    pxe pxeVar2 = new pxe();
                    pxeVar2.a = y8fVar.c;
                    pxeVar2.b = y8fVar.b;
                    vveVarB.h = new qxe(pxeVar2);
                    return new wve(vveVarB);
                }
                if (lbeVar instanceof of5) {
                    pf5 pf5Var = (pf5) ((of5) lbeVar).c.get(0);
                    vve vveVarB2 = wveVar.b();
                    vveVarB2.d = pf5Var.c;
                    pxe pxeVar3 = new pxe();
                    pxeVar3.a = pf5Var.b;
                    pxeVar3.b = pf5Var.a;
                    vveVarB2.h = new qxe(pxeVar3);
                    return new wve(vveVarB2);
                }
                if (lbeVar instanceof qpa) {
                    vve vveVarB3 = wveVar.b();
                    vveVarB3.d = ((qpa) lbeVar).c;
                    return new wve(vveVarB3);
                }
                if (!(lbeVar instanceof tud)) {
                    throw new UploadException("requestUrlSingle, can't request url for unknown media type= ".concat(sxe.s(wveVar.a.c)));
                }
                vve vveVarB4 = wveVar.b();
                vveVarB4.d = ((tud) lbeVar).c;
                return new wve(vveVarB4);
            case 2:
            default:
                yxe yxeVar = (yxe) obj;
                gwe gweVar = new gwe();
                wve wveVar2 = this.b;
                fwe fweVar = wveVar2.a;
                gweVar.b = fweVar.d;
                tu1 tu1Var = new tu1();
                tu1Var.c = fweVar.a;
                tu1Var.a = fweVar.c;
                tu1Var.b = fweVar.b;
                gweVar.a = tu1Var;
                gweVar.c = wveVar2.b;
                gweVar.d = wveVar2.c;
                gweVar.e = wveVar2.d;
                gweVar.f = wveVar2.e;
                gweVar.g = wveVar2.f;
                gweVar.h = wveVar2.g;
                qxe qxeVar = wveVar2.h;
                if (qxeVar == null) {
                    pxeVar = null;
                } else {
                    pxe pxeVar4 = new pxe();
                    pxeVar4.b = qxeVar.b;
                    pxeVar4.a = qxeVar.a;
                    pxeVar = pxeVar4;
                }
                gweVar.i = pxeVar;
                gweVar.j = wveVar2.i;
                yxeVar.getClass();
                return new y63(2, new uh(yxeVar, 26, gweVar));
            case 3:
                return new bt8(this.b, (osd) obj);
        }
    }
}
