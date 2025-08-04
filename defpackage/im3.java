package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class im3 extends lbe {
    public final /* synthetic */ int c;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im3(ws8 ws8Var, int i) {
        super(ws8Var);
        this.c = i;
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        ArrayList arrayList;
        int i = 0;
        switch (this.c) {
            case 0:
                str.getClass();
                if (str.equals("contactIds")) {
                    this.o = new ArrayList();
                    int iD = jjd.D(ws8Var);
                    while (i < iD) {
                        ((List) this.o).add(Long.valueOf(ws8Var.w0()));
                        i++;
                    }
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            case 1:
                str.getClass();
                if (str.equals("mentions")) {
                    this.o = zy.e(ws8Var);
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            case 2:
                str.getClass();
                if (str.equals("locations")) {
                    LinkedHashMap linkedHashMap = null;
                    if (ws8Var.n().a() == 8) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        int iX0 = ws8Var.x0();
                        for (int i2 = 0; i2 < iX0; i2++) {
                            Long lValueOf = Long.valueOf(jjd.J(ws8Var, 0L));
                            if (ws8Var.n().a() == 7) {
                                arrayList = new ArrayList();
                                int iS0 = ws8Var.s0();
                                for (int i3 = 0; i3 < iS0; i3++) {
                                    arrayList.add(em7.a(ws8Var));
                                }
                            } else {
                                ws8Var.z();
                                arrayList = null;
                            }
                            linkedHashMap2.put(lValueOf, arrayList);
                        }
                        linkedHashMap = linkedHashMap2;
                    } else {
                        ws8Var.z();
                    }
                    this.o = linkedHashMap;
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            default:
                str.getClass();
                if (str.equals("stats")) {
                    this.o = new HashMap();
                    int iK = jjd.K(ws8Var);
                    while (i < iK) {
                        ((Map) this.o).put(Long.valueOf(ws8Var.w0()), ks8.a(ws8Var));
                        i++;
                    }
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        switch (this.c) {
            case 0:
                return rf0.f(ete.p((List) this.o), "{contactIds=", "}");
            case 1:
                return rf0.f(ete.p((zy) this.o), "Response{mentions=", "}");
            case 2:
                return "Response{locations=" + ((LinkedHashMap) this.o) + "}";
            default:
                return rf0.f(ete.R((Map) this.o), "{stats=", "}");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im3(ws8 ws8Var) {
        super(ws8Var);
        this.c = 3;
        if (((Map) this.o) == null) {
            this.o = Collections.emptyMap();
        }
    }
}
