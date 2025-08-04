package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final /* synthetic */ class iwe implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ iwe(bt8 bt8Var, int i) {
        this.a = i;
        this.b = bt8Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        Object kccVar;
        Object kccVar2;
        Object kccVar3;
        Object kccVar4;
        Object kccVar5;
        m00 m00Var = (m00) obj;
        switch (this.a) {
            case 0:
                m00Var.k = 100.0f;
                m00Var.i = g10.c;
                bt8 bt8Var = this.b;
                wve wveVar = bt8Var.a;
                String str = wveVar.b;
                m00Var.m = str;
                m00Var.u = lp.x(str);
                j10 j10Var = m00Var.a;
                int i = j10Var == null ? -1 : jwe.$EnumSwitchMapping$0[j10Var.ordinal()];
                qxe qxeVar = wveVar.h;
                if (i == 1) {
                    a10 a10Var = m00Var.b;
                    if (a10Var == null) {
                        a10Var = a10.A0;
                    }
                    z00 z00VarB = a10Var.b();
                    z00VarB.g = qxeVar.a;
                    m00Var.b = new a10(z00VarB);
                    break;
                } else if (i == 2) {
                    l00 l00Var = m00Var.e;
                    if (l00Var == null) {
                        l00Var = l00.j;
                    }
                    k00 k00VarA = l00Var.a();
                    k00VarA.e = qxeVar.a;
                    k00VarA.a = qxeVar.b;
                    m00Var.e = new l00(k00VarA);
                    break;
                } else if (i == 3) {
                    k10 k10VarA = m00Var.c().a();
                    k10VarA.a = qxeVar.b;
                    k10VarA.l = qxeVar.a;
                    m00Var.d = new n10(k10VarA);
                    break;
                } else if (i == 4) {
                    u00 u00VarA = m00Var.b().a();
                    u00VarA.a = qxeVar.b;
                    u00VarA.d = qxeVar.a;
                    m00Var.r = new v00(u00VarA);
                    break;
                } else if (i == 5) {
                    m00Var.f = fu7.s(bt8Var.b);
                    break;
                } else {
                    udd.s("UploadDraftMediaWorker", "Unknown attach type " + m00Var.a, null);
                    break;
                }
            case 1:
                m00Var.i = g10.X;
                wve wveVar2 = this.b.a;
                fwe fweVar = wveVar2.a;
                m00Var.m = fweVar.a;
                m00Var.u = fweVar.b;
                m00Var.k = wveVar2.e;
                m00Var.o = wveVar2.f;
                break;
            default:
                m00Var.k = 100.0f;
                m00Var.i = g10.c;
                j10 j10Var2 = m00Var.a;
                int i2 = j10Var2 == null ? -1 : wwe.$EnumSwitchMapping$0[j10Var2.ordinal()];
                bt8 bt8Var2 = this.b;
                wve wveVar3 = bt8Var2.a;
                if (i2 == 1) {
                    String str2 = wveVar3.h.a;
                    a10 a10Var2 = m00Var.b;
                    if (a10Var2 == null) {
                        a10Var2 = a10.A0;
                    }
                    z00 z00VarB2 = a10Var2.b();
                    z00VarB2.g = str2;
                    m00Var.b = new a10(z00VarB2);
                    String str3 = wveVar3.b;
                    m00Var.m = str3;
                    try {
                        kccVar = Long.valueOf(new File(str3).lastModified());
                    } catch (Throwable th) {
                        kccVar = new kcc(th);
                    }
                    if (kccVar instanceof kcc) {
                        kccVar = 0L;
                    }
                    m00Var.u = ((Number) kccVar).longValue();
                    break;
                } else if (i2 == 2) {
                    qxe qxeVar2 = wveVar3.h;
                    long j = qxeVar2.b;
                    l00 l00Var2 = m00Var.e;
                    if (l00Var2 == null) {
                        l00Var2 = l00.j;
                    }
                    k00 k00VarA2 = l00Var2.a();
                    k00VarA2.e = qxeVar2.a;
                    k00VarA2.a = j;
                    m00Var.e = new l00(k00VarA2);
                    String str4 = wveVar3.b;
                    m00Var.m = str4;
                    try {
                        kccVar2 = Long.valueOf(new File(str4).lastModified());
                    } catch (Throwable th2) {
                        kccVar2 = new kcc(th2);
                    }
                    if (kccVar2 instanceof kcc) {
                        kccVar2 = 0L;
                    }
                    m00Var.u = ((Number) kccVar2).longValue();
                    break;
                } else if (i2 == 3) {
                    qxe qxeVar3 = wveVar3.h;
                    long j2 = qxeVar3.b;
                    k10 k10VarA2 = m00Var.c().a();
                    k10VarA2.a = j2;
                    k10VarA2.l = qxeVar3.a;
                    m00Var.d = new n10(k10VarA2);
                    String str5 = wveVar3.b;
                    m00Var.m = str5;
                    try {
                        kccVar3 = Long.valueOf(new File(str5).lastModified());
                    } catch (Throwable th3) {
                        kccVar3 = new kcc(th3);
                    }
                    if (kccVar3 instanceof kcc) {
                        kccVar3 = 0L;
                    }
                    m00Var.u = ((Number) kccVar3).longValue();
                    break;
                } else if (i2 == 4) {
                    qxe qxeVar4 = wveVar3.h;
                    long j3 = qxeVar4.b;
                    u00 u00VarA2 = m00Var.b().a();
                    u00VarA2.a = j3;
                    u00VarA2.d = qxeVar4.a;
                    m00Var.r = new v00(u00VarA2);
                    String str6 = wveVar3.b;
                    m00Var.m = str6;
                    try {
                        kccVar4 = Long.valueOf(new File(str6).lastModified());
                    } catch (Throwable th4) {
                        kccVar4 = new kcc(th4);
                    }
                    if (kccVar4 instanceof kcc) {
                        kccVar4 = 0L;
                    }
                    m00Var.u = ((Number) kccVar4).longValue();
                    break;
                } else if (i2 == 5) {
                    m00Var.f = fu7.s(bt8Var2.b);
                    String str7 = wveVar3.b;
                    m00Var.m = str7;
                    try {
                        kccVar5 = Long.valueOf(new File(str7).lastModified());
                    } catch (Throwable th5) {
                        kccVar5 = new kcc(th5);
                    }
                    if (kccVar5 instanceof kcc) {
                        kccVar5 = 0L;
                    }
                    m00Var.u = ((Number) kccVar5).longValue();
                    break;
                }
                break;
        }
    }
}
