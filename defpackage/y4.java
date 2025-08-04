package defpackage;

import android.app.Application;
import android.content.Context;
import one.me.calls.impl.service.CallServiceImpl;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class y4 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ y4(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new zy9(w4Var.d(g2b.class), w4Var.d(c5.class), (a5) w4Var.c(a5.class), w4Var.d(luf.class));
            case 1:
                Context context = (Context) w4Var.c(Context.class);
                a5 a5Var = (a5) w4Var.c(a5.class);
                w4Var.d(g15.class);
                return new c5(context, a5Var);
            case 2:
                return new n70((Context) w4Var.c(Context.class), (a5) w4Var.c(a5.class), w4Var.d(c5.class), w4Var.d(zy9.class), w4Var.d(luf.class));
            case 3:
                return new yy9(w4Var.d(sce.class), w4Var.d(f03.class), w4Var.d(xzc.class), w4Var.d(rf4.class));
            case 4:
                return new m1a(w4Var.d(sce.class), w4Var.d(f03.class), w4Var.d(zy9.class));
            case 5:
                return new r2a(w4Var.d(sce.class));
            case 6:
                return new d8a(w4Var.d(sce.class));
            case 7:
                return new y6a(w4Var.d(sce.class));
            case 8:
                return new sw8((pae) w4Var.c(pae.class), (ua3) w4Var.c(ua3.class), w4Var.d(jr0.class), w4Var.d(pge.class), w4Var.d(p97.class), (Context) w4Var.c(Context.class));
            case 9:
                r7e r7eVarD = w4Var.d(bf5.class);
                r7e r7eVarD2 = w4Var.d(tf4.class);
                r7e r7eVarD3 = w4Var.d(f03.class);
                r7e r7eVarD4 = w4Var.d(jc5.class);
                r7e r7eVarD5 = w4Var.d(wae.class);
                Context context2 = (Context) w4Var.c(Context.class);
                return new yy(r7eVarD, r7eVarD2, r7eVarD3, w4Var.d(sya.class), r7eVarD4, r7eVarD5, w4Var.d(zf3.class), w4Var.d(q7f.class), w4Var.d(c4f.class), w4Var.d(v70.class), w4Var.d(hy.class), w4Var.d(wz.class), w4Var.d(hb2.class), w4Var.d(lz.class), w4Var.d(b6f.class), w4Var.d(wn8.class), w4Var.d(jb5.class), context2);
            case 10:
                return new wn8(w4Var.d(pv3.class), w4Var.d(p97.class), w4Var.d(jr0.class), w4Var.d(w6a.class), w4Var.d(o4a.class), (Context) w4Var.c(Context.class));
            case 11:
                r7e r7eVarD6 = w4Var.d(w6a.class);
                r7e r7eVarD7 = w4Var.d(rp8.class);
                r7e r7eVarD8 = w4Var.d(ap3.class);
                r7e r7eVarD9 = w4Var.d(n1b.class);
                r7e r7eVarD10 = w4Var.d(sw8.class);
                yy yyVar = (yy) w4Var.c(yy.class);
                wn8 wn8Var = (wn8) w4Var.c(wn8.class);
                r7e r7eVarD11 = w4Var.d(zf3.class);
                Context context3 = (Context) w4Var.c(Context.class);
                r7e r7eVarD12 = w4Var.d(ip.class);
                r7e r7eVarD13 = w4Var.d(dhe.class);
                r7e r7eVarD14 = w4Var.d(f03.class);
                r7e r7eVarD15 = w4Var.d(pae.class);
                r7e r7eVarD16 = w4Var.d(Context.class);
                r7e r7eVarD17 = w4Var.d(rp8.class);
                w4Var.d(bv2.class);
                ny nyVar = new ny(r7eVarD12, r7eVarD13, r7eVarD14, r7eVarD15, r7eVarD16, r7eVarD17, w4Var.d(zf3.class), w4Var.d(w6a.class));
                r7e r7eVarD18 = w4Var.d(r59.class);
                r7e r7eVarD19 = w4Var.d(wz.class);
                r7e r7eVarD20 = w4Var.d(bv2.class);
                return new l3a(r7eVarD6, r7eVarD7, r7eVarD10, r7eVarD8, r7eVarD11, r7eVarD9, context3, yyVar, wn8Var, nyVar, r7eVarD18, r7eVarD19, r7eVarD20);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new fg0(w4Var.d(qna.class), w4Var.d(ap3.class), w4Var.d(w94.class), w4Var.d(pae.class));
            case 13:
                return new mq1((ro1) w4Var.c(ro1.class), w4Var.d(f03.class), w4Var.d(m1a.class), w4Var.d(q0a.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                jj7 jj7Var = new jj7(w4Var.d(f03.class), w4Var.d(xzc.class), w4Var.d(jq1.class));
                r7e r7eVarD21 = w4Var.d(Context.class);
                r7e r7eVarD22 = w4Var.d(eq1.class);
                r7e r7eVarD23 = w4Var.d(q0a.class);
                r7e r7eVarD24 = w4Var.d(f03.class);
                r7e r7eVarD25 = w4Var.d(xzc.class);
                g1b g1bVar = new g1b();
                r7e r7eVarD26 = w4Var.d(rf4.class);
                r7e r7eVarD27 = w4Var.d(q0a.class);
                r7e r7eVarD28 = w4Var.d(xzc.class);
                ez0 ez0Var = new ez0();
                l83 l83Var = new l83();
                l83Var.e = jj7Var;
                l83Var.g = jj7Var;
                l83Var.f = jj7Var;
                l83Var.c = new dz0(0, r7eVarD26);
                ((q0a) r7eVarD27.getValue()).getClass();
                vqc vqcVar = (vqc) ((xzc) r7eVarD28.getValue());
                vqcVar.getClass();
                if (((int) vqcVar.o(PmsKey.f24debugmode, 0)) == 3) {
                    l83Var.d = ez0Var;
                }
                g1bVar.l = l83Var.h().a();
                return new c51(r7eVarD21, r7eVarD22, r7eVarD23, new v94(g1bVar), r7eVarD24, r7eVarD25, w4Var.d(jb5.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                l21 l21Var = new l21((kp1) w4Var.c(kp1.class), w4Var.d(vp1.class), w4Var.d(km1.class));
                r7e r7eVarD29 = w4Var.d(Application.class);
                r7e r7eVarD30 = w4Var.d(dj1.class);
                r7e r7eVarD31 = w4Var.d(vp1.class);
                r7e r7eVarD32 = w4Var.d(bt3.class);
                w4Var.d(d11.class);
                kp1 kp1Var = (kp1) w4Var.c(kp1.class);
                r7e r7eVarD33 = w4Var.d(dq4.class);
                r7e r7eVarD34 = w4Var.d(fdc.class);
                r7e r7eVarD35 = w4Var.d(qz0.class);
                r7e r7eVarD36 = w4Var.d(cq1.class);
                r7e r7eVarD37 = w4Var.d(boc.class);
                r7e r7eVarD38 = w4Var.d(aka.class);
                r7e r7eVarD39 = w4Var.d(qka.class);
                r7e r7eVarD40 = w4Var.d(xp1.class);
                r7e r7eVarD41 = w4Var.d(wi4.class);
                r7e r7eVarD42 = w4Var.d(n11.class);
                ro1 ro1Var = (ro1) w4Var.c(ro1.class);
                r7e r7eVarD43 = w4Var.d(jp1.class);
                r7e r7eVarD44 = w4Var.d(pae.class);
                r7e r7eVarD45 = w4Var.d(q0a.class);
                r7e r7eVarD46 = w4Var.d(pv3.class);
                w4Var.d(f03.class);
                return new ep1(r7eVarD29, r7eVarD30, r7eVarD31, r7eVarD32, r7eVarD33, r7eVarD35, r7eVarD34, r7eVarD41, r7eVarD39, r7eVarD42, r7eVarD36, r7eVarD38, r7eVarD37, w4Var.d(nnc.class), r7eVarD40, r7eVarD43, r7eVarD44, r7eVarD45, r7eVarD46, w4Var.d(ip.class), w4Var.d(xzc.class), w4Var.d(jb5.class), w4Var.d(iq1.class), w4Var.d(qna.class), w4Var.d(vx0.class), ro1Var, l21Var, kp1Var, w4Var.d(r59.class), w4Var.d(di3.class));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new py0(w4Var.d(bt3.class), w4Var.d(d11.class), w4Var.d(qz0.class), w4Var.d(nnc.class), (ro1) w4Var.c(ro1.class), w4Var.d(rj3.class), (km1) w4Var.c(km1.class));
            case LangUtils.HASH_SEED /* 17 */:
                km1 km1Var = new km1(w4Var.d(pae.class), w4Var.d(ap3.class), w4Var.d(f03.class), w4Var.d(r59.class));
                return new oka(w4Var.d(bt3.class), w4Var.d(nnc.class), (ro1) w4Var.c(ro1.class), km1Var, new rb1(w4Var.d(nnc.class)), w4Var.d(vp1.class), w4Var.d(rj3.class));
            case 18:
                return new vp1();
            case 19:
                return new bt3();
            case 20:
                return new dq4((ro1) w4Var.c(ro1.class));
            case 21:
                return new d11(w4Var.d(bt3.class));
            case 22:
                return new rz0(w4Var.d(bt3.class), new bo1(w4Var.d(Context.class), w4Var.d(d11.class), new nib(w4Var.d(mib.class)), w4Var.d(q0a.class), w4Var.d(xzc.class)));
            case 23:
                return CallServiceImpl.w0;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new rka(w4Var.d(bt3.class), w4Var.d(aka.class), w4Var.d(d11.class));
            case 25:
                return new wi4(w4Var.d(qka.class), (ro1) w4Var.c(ro1.class));
            case 26:
                return new jp1(w4Var.d(tt0.class), w4Var.d(pae.class));
            case 27:
                return new x11((ro1) w4Var.c(ro1.class), w4Var.d(bv2.class), w4Var.d(pk.class), w4Var.d(jp1.class), w4Var.d(w6a.class), w4Var.d(pae.class), w4Var.d(di3.class), w4Var.d(rj3.class), w4Var.d(r59.class));
            case 28:
                return new eq1();
            default:
                return new ro1(w4Var.d(pae.class), w4Var.d(ku3.class));
        }
    }
}
