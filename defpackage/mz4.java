package defpackage;

import android.content.Context;
import android.graphics.Color;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final /* synthetic */ class mz4 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ mz4(int i, nz4 nz4Var) {
        this.a = 0;
        this.b = i;
        this.c = "one.me.webapp.domain.jsbridge.SuccessResponse.Status";
        this.o = nz4Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                int i = this.b;
                syc[] sycVarArr = new syc[i];
                for (int i2 = 0; i2 < i; i2++) {
                    sycVarArr[i2] = h2g.a(((String) this.c) + '.' + ((nz4) this.o).e[i2], t0e.i, new syc[0]);
                }
                return sycVarArr;
            case 1:
                final l7c l7cVar = new l7c();
                Widget widget = (Widget) this.o;
                Context context = widget.getContext();
                uh1 uh1Var = (uh1) this.c;
                CharSequence charSequenceA = uh1Var.C.a(context);
                if (charSequenceA == null) {
                    charSequenceA = "";
                }
                final int i3 = 0;
                s16 s16Var = new s16() { // from class: ned
                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i3) {
                            case 0:
                                Object obj = l7cVar.a;
                                wia wiaVar = oed.b;
                                if (hhd.f(obj, wiaVar != null ? (gba) wiaVar.b : null)) {
                                    oed.b = null;
                                }
                                break;
                            default:
                                Object obj2 = l7cVar.a;
                                wia wiaVar2 = oed.b;
                                if (hhd.f(obj2, wiaVar2 != null ? (gba) wiaVar2.b : null)) {
                                    oed.b = null;
                                }
                                break;
                        }
                        return jue.a;
                    }
                };
                hba hbaVar = new hba(widget);
                hbaVar.i(charSequenceA);
                Integer num = uh1Var.D;
                if (num != null) {
                    hbaVar.f(new vba(num.intValue()));
                }
                hbaVar.d(new bm1(3, s16Var));
                hbaVar.c(new pba(0, this.b, 3));
                gba gbaVarJ = hbaVar.j();
                l7cVar.a = gbaVarJ;
                return gbaVarJ;
            case 2:
                final l7c l7cVar2 = new l7c();
                final int i4 = 1;
                s16 s16Var2 = new s16() { // from class: ned
                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i4) {
                            case 0:
                                Object obj = l7cVar2.a;
                                wia wiaVar = oed.b;
                                if (hhd.f(obj, wiaVar != null ? (gba) wiaVar.b : null)) {
                                    oed.b = null;
                                }
                                break;
                            default:
                                Object obj2 = l7cVar2.a;
                                wia wiaVar2 = oed.b;
                                if (hhd.f(obj2, wiaVar2 != null ? (gba) wiaVar2.b : null)) {
                                    oed.b = null;
                                }
                                break;
                        }
                        return jue.a;
                    }
                };
                hba hbaVar2 = new hba((Widget) this.c);
                vh1 vh1Var = (vh1) this.o;
                hbaVar2.h(vh1Var.C);
                hbaVar2.f(yba.a);
                hbaVar2.g(aca.a);
                hbaVar2.d(new joc(s16Var2, 2, vh1Var.D));
                hbaVar2.c(new pba(0, this.b, 3));
                gba gbaVarJ2 = hbaVar2.j();
                l7cVar2.a = gbaVarJ2;
                return gbaVarJ2;
            case 3:
                l7c l7cVar3 = new l7c();
                nya nyaVar = new nya(l7cVar3, 21, (s16) this.o);
                hba hbaVar3 = new hba((Widget) this.c);
                hbaVar3.h(new hge(ftb.call_screen_snackbar_title));
                hbaVar3.a(new hge(ftb.call_screen_snackbar_caption));
                hbaVar3.f(new uba(cnb.ic_connection_fill_28, Color.parseColor("#FFD60A")));
                hbaVar3.g(new dca(new hge(ftb.call_screen_snackbar_button_text)));
                qba qbaVar = qba.b;
                fca fcaVar = hbaVar3.b;
                zba zbaVar = fcaVar.a;
                if (zbaVar instanceof yba) {
                    zbaVar = wba.a;
                }
                hbaVar3.b = fca.a(fcaVar, zbaVar, null, null, null, null, qbaVar, 30);
                hbaVar3.c(new pba(0, this.b, 3));
                hbaVar3.d(new bm1(4, nyaVar));
                gba gbaVarJ3 = hbaVar3.j();
                l7cVar3.a = gbaVarJ3;
                return gbaVarJ3;
            default:
                return k2e.d((String) this.c, this.b, (n62) ((yha) this.o).a);
        }
    }

    public /* synthetic */ mz4(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.o = obj2;
    }

    public /* synthetic */ mz4(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.o = obj2;
        this.b = i;
    }
}
