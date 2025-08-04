package defpackage;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.rlottie.NativeLibraryLoader;
import one.me.rlottie.RLottie;
import one.me.sdk.media.ffmpeg.WebmConfig;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class uz9 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ uz9(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        int i = 1;
        switch (this.b) {
            case 0:
                return (xh0) w4Var.c(o6a.class);
            case 1:
                return new wz9(w4Var);
            case 2:
                return new zz9(w4Var);
            case 3:
                mb5.a.getClass();
                return oa2.o;
            case 4:
                return new dd5();
            case 5:
                qw9 qw9Var = (qw9) w4Var.c(qw9.class);
                rf4 rf4Var = (rf4) w4Var.c(rf4.class);
                xzc xzcVar = (xzc) w4Var.c(xzc.class);
                pw9 pw9VarA = qw9Var.a();
                pw9VarA.c.clear();
                vqc vqcVar = (vqc) xzcVar;
                vqcVar.getClass();
                if (t14.a((int) vqcVar.o(PmsKey.f24debugmode, 0)) != t14.DISABLED) {
                    pw9VarA.d.add(new qq0(i, "gyb"));
                } else {
                    rf4Var.e();
                }
                return new gyb(new qw9(pw9VarA));
            case 6:
                return new dm6(new rd(new r7e(new jq2(w4Var, 8)), (zpe) w4Var.c(zpe.class)));
            case 7:
                return new fce(new r7e(new jq2(w4Var, 9)));
            case 8:
                return new tae(w4Var.d(lce.class), w4Var.d(fce.class), w4Var.d(g2b.class), w4Var.d(bf5.class), w4Var.d(mbe.class), w4Var.d(g15.class), w4Var.d(ed3.class));
            case 9:
                ((fb6) ((ezd) w4Var.c(ezd.class))).a();
                r7e r7eVarD = w4Var.d(tae.class);
                r7e r7eVarD2 = w4Var.d(pu4.class);
                w4Var.d(mtf.class);
                return new uu4(r7eVarD, r7eVarD2);
            case 10:
                return new qu4(w4Var.d(wv4.class), w4Var.d(ji.class));
            case 11:
                return new wv4((Context) w4Var.c(Context.class), w4Var.d(pae.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new a0a(w4Var);
            case 13:
                return (fu4) w4Var.c(wv4.class);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return swb.D((Context) w4Var.c(Context.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new RLottie.Config((Context) w4Var.c(Context.class), true, NativeLibraryLoader.INSTANCE.getDefault(), 0.0f, new lu7(), 8, null);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new WebmConfig.Config(null, new s59(), 1, null);
            case LangUtils.HASH_SEED /* 17 */:
                return new eg9((Context) w4Var.c(Context.class), new r7e(new jq2(w4Var, 10)), new n7a(w4Var.d(qw9.class)), new x3a(20, w4Var), Runtime.getRuntime().availableProcessors(), new wwc(w4Var), new jq2(w4Var, 12));
            case 18:
                int i2 = cic.Y;
                int i3 = cic.r;
                return new yt4();
            case 19:
                return new fq6((j2b) w4Var.c(j2b.class), w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(x4a.class));
            case 20:
                return new vl((Application) w4Var.c(Application.class), w4Var.d(j2b.class), new r7e(yr3.x0), (q0a) w4Var.c(q0a.class));
            case 21:
                r7e r7eVarD3 = w4Var.d(n1b.class);
                r7e r7eVarD4 = w4Var.d(di3.class);
                r7e r7eVarD5 = w4Var.d(t52.class);
                r7e r7eVarD6 = w4Var.d(xce.class);
                j54 j54Var = new j54();
                j54Var.a = w4Var;
                j54Var.b = r7eVarD3;
                j54Var.c = r7eVarD4;
                j54Var.o = r7eVarD5;
                j54Var.X = r7eVarD6;
                return new ka3(j54Var);
            case 22:
                return new r4a(w4Var.d(i6a.class), w4Var.d(b9e.class), (pae) w4Var.c(pae.class));
            case 23:
                return q0a.a;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return (ku3) y93.h.getValue();
            case 25:
                p7c p7cVar = new p7c("^TTSession#.*$");
                return new i6a((c6a) w4Var.c(op.class), new d6a(p23.B(new e6a("all-logs", null, p7cVar, 0, 26), new e6a("important-logs", p7cVar, null, 2048, 12), new e6a("missed-contacts", new p7c("^MissedContactsController.*$"), null, 4096, 12), new e6a("calls-sdk-logs", new p7c("^CallsSdk.*$"), null, 4096, 12), new e6a("analytics", new p7c("^LogController.*$"), null, 8192, 12)), w4Var.d(mg5.class), new jq2(w4Var, 13), new jq2(w4Var, 14)));
            case 26:
                Context context = (Context) w4Var.c(Context.class);
                Logger logger = loa.h;
                if (context == null) {
                    throw new IllegalArgumentException("context could not be null.");
                }
                lv1 lv1Var = new lv1(3, context.getAssets());
                p94 p94Var = new p94(lv1Var);
                k39 k39Var = p94Var.a;
                m99 m99Var = p94Var.b;
                w83 w83Var = new w83();
                nxc nxcVar = new nxc();
                nxcVar.a = lv1Var;
                nxcVar.b = k39Var;
                nxcVar.c = w83Var;
                nxcVar.o = new ConcurrentHashMap();
                otf otfVar = new otf();
                otfVar.a = m99Var;
                otfVar.b = nxcVar;
                return new loa(otfVar, d8.s());
            case 27:
                w4Var.d(to8.class);
                w4Var.d(t52.class);
                w4Var.d(f3d.class);
                w4Var.d(aq.class);
                w4Var.d(i03.class);
                w4Var.d(pk.class);
                w4Var.d(tt0.class);
                w4Var.d(mg5.class);
                ((q0a) w4Var.c(q0a.class)).getClass();
                int i4 = zp4.o;
                zp4.e(mt0.P(12, eq4.HOURS));
                w4Var.d(y3a.class);
                w4Var.d(pae.class);
                return new kk0();
            case 28:
                return (pv3) w4Var.c(op.class);
            default:
                return (dd) w4Var.c(pp.class);
        }
    }
}
