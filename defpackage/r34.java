package defpackage;

import androidx.media3.common.VideoFrameProcessingException;
import com.google.android.exoplayer2.PlaybackException;
import java.util.List;
import javax.inject.Provider;
import one.me.folders.edit.FolderEditScreen;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector;
import ru.ok.android.externcalls.analytics.internal.upload.Uploader;
import ru.ok.android.externcalls.sdk.utils.cancelable.Cancelable;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class r34 implements kh7, of3, ub4, h4f, Cancelable, j26, ar7, Provider, Uploader.IdleStateProvider, lh7, cy, gl0, hl0, tn1, otc, e26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r34(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.gl0, defpackage.hl0
    public long a(long j) {
        switch (this.a) {
            case 25:
                return mze.k((j * r8.f) / 1000000, 0L, ((ti5) this.b).k - 1);
            default:
                return oze.k((j * r8.f) / 1000000, 0L, ((ti5) this.b).k - 1);
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        pib pibVar = (pib) obj;
        aa4 aa4Var = (aa4) this.b;
        aa4Var.getClass();
        udd.p("aa4", "success connect to host: %s", pibVar.f.toString());
        aa4Var.l(pibVar);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 8:
                return new au4(((au4) this.b).b, (List) obj);
            case 9:
                return ((nu4) this.b).e((CharSequence) obj);
            default:
                moe moeVar = (moe) obj;
                ((my5) this.b).getClass();
                return moeVar;
        }
    }

    @Override // defpackage.h4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
        pqe pqeVar = (pqe) ((gvf) this.b).b;
        pqeVar.getClass();
        pqeVar.Y.execute(new zo5(pqeVar, 29, videoFrameProcessingException));
    }

    @Override // ru.ok.android.externcalls.sdk.utils.cancelable.Cancelable
    public void cancel() {
        ((xi4) this.b).f();
    }

    @Override // defpackage.cy
    public void d(String str, Throwable th) {
        udd.s(((f3) ((ue5) this.b).b.a).e, str, th);
    }

    @Override // defpackage.ar7
    public void e() {
        OneMeDraweeView oneMeDraweeView = ((ev4) this.b).K0;
        if (oneMeDraweeView != null) {
            oneMeDraweeView.setVisibility(8);
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return ((Uploader) this.b).getSink();
    }

    @Override // defpackage.otc
    public int i(int i) {
        int iL = ((pg7) ((FolderEditScreen) this.b).X.C(i)).getL0();
        if ((536870911 & iL) == 8) {
            return 0;
        }
        if ((536870912 & iL) != 0) {
            return 1;
        }
        if ((1073741824 & iL) != 0) {
            return 2;
        }
        return (iL & Integer.MIN_VALUE) != 0 ? 3 : 4;
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((n35) obj).getClass();
                udd.s("n35", "onPlayerError", (PlaybackException) obj2);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((gya) obj).q((y78) obj2);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((hya) obj).S((vw3) obj2);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((gya) obj).q(((g45) obj2).a.Z0);
                break;
            case LangUtils.HASH_SEED /* 17 */:
                ((hya) obj).b0(((h45) obj2).a.c1);
                break;
            case 18:
                ((gya) obj).s((y29) obj2);
                break;
            case 19:
                ((hya) obj).s0((a39) obj2);
                break;
            case 20:
                ((gya) obj).o((sf4) obj2);
                break;
            case 21:
                ((hya) obj).w((r8f) obj2);
                break;
            default:
                j93 j93Var = (j93) ((s39) obj2).a;
                ((ig8) obj).getClass();
                l68 l68Var = ((gs4) ((hs4) j93Var.a.get(0)).a.get(0)).a;
                break;
        }
    }

    @Override // ru.ok.android.externcalls.analytics.internal.upload.Uploader.IdleStateProvider
    public boolean isIdle() {
        return ((EventQueueCollector.IdleStateProvider) this.b).isIdle();
    }

    @Override // defpackage.ub4
    public e8c m(int i, uoe uoeVar, int[] iArr) {
        ts6 ts6VarI = ws6.i();
        for (int i2 = 0; i2 < uoeVar.a; i2++) {
            int i3 = i2;
            ts6VarI.a(new ib4(i, uoeVar, i3, (nb4) this.b, iArr[i2]));
        }
        return ts6VarI.j();
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        bp5 bp5Var = (bp5) this.b;
        bp5Var.getClass();
        bp5Var.b.execute(new zo5(bp5Var, 0, sn1Var));
        return "triggerAePrecapture";
    }

    public /* synthetic */ r34(fd fdVar, PlaybackException playbackException) {
        this.a = 0;
        this.b = playbackException;
    }

    public /* synthetic */ r34(s39 s39Var, iqe iqeVar) {
        this.a = 23;
        this.b = s39Var;
    }
}
