package defpackage;

import android.view.View;
import java.util.Map;
import one.me.chatscreen.ChatScreen;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class uua implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PinBarsWidget b;

    public /* synthetic */ uua(PinBarsWidget pinBarsWidget, int i) {
        this.a = i;
        this.b = pinBarsWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tva tvaVar;
        boolean z;
        Map map;
        lue lueVar;
        lue lueVar2;
        a34 a34VarZ1 = null;
        PinBarsWidget pinBarsWidget = this.b;
        switch (this.a) {
            case 0:
                int i = PinBarsWidget.x0;
                sua suaVarL0 = pinBarsWidget.l0();
                Object parentController = pinBarsWidget.getParentController();
                vua vuaVar = parentController instanceof vua ? (vua) parentController : null;
                int measuredHeight = vuaVar != null ? ((ChatScreen) vuaVar).x0().getMeasuredHeight() : 0;
                tva tvaVar2 = suaVarL0.c;
                if (tvaVar2 != null) {
                    qod qodVar = tvaVar2.g;
                    if (qodVar == null || !qodVar.isActive()) {
                        tvaVar2.g = xs7.E(tvaVar2.d, ((n3a) tvaVar2.b).b(), null, new sva(tvaVar2, measuredHeight, null), 2);
                        break;
                    }
                }
                break;
            case 1:
                int i2 = PinBarsWidget.x0;
                sua suaVarL02 = pinBarsWidget.l0();
                rua ruaVar = suaVarL02.b;
                Long l = ruaVar.c;
                if (l != null && (tvaVar = suaVarL02.c) != null) {
                    long jLongValue = l.longValue();
                    z = ruaVar.o == 1;
                    Object value = tvaVar.h.getValue();
                    xva xvaVar = value instanceof xva ? (xva) value : null;
                    if (xvaVar != null) {
                        iva.c.getClass();
                        a34VarZ1 = iva.Z1(jLongValue, xvaVar.a, z);
                    }
                    if (a34VarZ1 != null) {
                        taf.o(suaVarL02.D0, a34VarZ1);
                        break;
                    }
                }
                break;
            case 2:
                int i3 = PinBarsWidget.x0;
                sua suaVarL03 = pinBarsWidget.l0();
                ((nb9) suaVarL03.A0.b).t();
                suaVarL03.Y.h();
                jme jmeVar = pinBarsWidget.a;
                if (jmeVar != null) {
                    jmeVar.dismiss();
                }
                pinBarsWidget.a = null;
                break;
            case 3:
                int i4 = PinBarsWidget.x0;
                rya ryaVar = pinBarsWidget.l0().A0;
                nb9 nb9Var = (nb9) ryaVar.b;
                boolean z2 = nb9Var.x;
                v40 v40Var = ryaVar.a;
                if (!z2) {
                    if (nb9Var.w) {
                        ((nb9) v40Var.a).r();
                        break;
                    }
                } else {
                    ((nb9) v40Var.a).q();
                    break;
                }
                break;
            case 4:
                int i5 = PinBarsWidget.x0;
                sua suaVarL04 = pinBarsWidget.l0();
                rua ruaVar2 = suaVarL04.b;
                Long l2 = ruaVar2.c;
                z = ruaVar2.o == 1;
                ua9 ua9VarN = ((nb9) suaVarL04.A0.b).n();
                if (ua9VarN != null && (map = ua9VarN.c) != null) {
                    Object obj = map.get("MediaMetadata.Extra.MESSAGE_ID");
                    Long l3 = obj instanceof Long ? (Long) obj : null;
                    if (l3 != null) {
                        long jLongValue2 = l3.longValue();
                        if (l2 == null) {
                            Object obj2 = map.get("MediaMetadata.Extra.CHAT_ID");
                            Long l4 = obj2 instanceof Long ? (Long) obj2 : null;
                            if (l4 != null) {
                                long jLongValue3 = l4.longValue();
                                iva.c.getClass();
                                a34VarZ1 = iva.Z1(jLongValue3, jLongValue2, z);
                            }
                        } else {
                            iva ivaVar = iva.c;
                            long jLongValue4 = l2.longValue();
                            ivaVar.getClass();
                            a34VarZ1 = iva.Z1(jLongValue4, jLongValue2, z);
                        }
                    }
                }
                if (a34VarZ1 != null) {
                    taf.o(suaVarL04.D0, a34VarZ1);
                    break;
                }
                break;
            case 5:
                int i6 = PinBarsWidget.x0;
                sua suaVarL05 = pinBarsWidget.l0();
                Object parentController2 = pinBarsWidget.getParentController();
                vua vuaVar2 = parentController2 instanceof vua ? (vua) parentController2 : null;
                int measuredHeight2 = vuaVar2 != null ? ((ChatScreen) vuaVar2).x0().getMeasuredHeight() : 0;
                oue oueVar = suaVarL05.o;
                if (oueVar != null && (lueVar = (lue) oueVar.i.a.getValue()) != null) {
                    xs7.E(oueVar.a, ((n3a) oueVar.c).b(), null, new mue(oueVar, lueVar.a, null), 2);
                    oueVar.h.setValue(null);
                    hba hbaVar = (hba) oueVar.f.getValue();
                    hbaVar.c(new pba(0, measuredHeight2, 3));
                    hbaVar.f(new vba(phc.A));
                    hbaVar.h(new hge(b8a.h));
                    hbaVar.j();
                    break;
                }
                break;
            default:
                int i7 = PinBarsWidget.x0;
                oue oueVar2 = pinBarsWidget.l0().o;
                if (oueVar2 != null && (lueVar2 = (lue) oueVar2.i.a.getValue()) != null) {
                    xs7.E(oueVar2.a, ((n3a) oueVar2.c).b(), null, new nue(oueVar2, lueVar2.a, null), 2);
                    oueVar2.h.setValue(null);
                    break;
                }
                break;
        }
    }
}
