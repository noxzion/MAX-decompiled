package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import androidx.fragment.app.b;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import org.apache.http.util.LangUtils;
import ru.ok.messages.media.attaches.fragments.FrgAttachPhoto;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.mediabar.FrgLocalVideo;
import ru.ok.messages.messages.widgets.MessageComposeEditText;
import ru.ok.messages.settings.FrgMediaSettings;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes.dex */
public final /* synthetic */ class hy5 implements e26, igb, uw9, of3, cr3, x1b, bid, tn1, ou9, v1b, ar7, d38, e38, y48, r3e, le8, nf3, je8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hy5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        int contentHeight;
        FrgLocalVideo frgLocalVideo = (FrgLocalVideo) this.b;
        b bVarC0 = frgLocalVideo.c0();
        if (bVarC0 == null) {
            contentHeight = 0;
        } else {
            int iA = dh4.a(bVarC0);
            if (bVarC0 instanceof ActLocalMedias) {
                ActLocalMedias actLocalMedias = (ActLocalMedias) bVarC0;
                ze9 ze9Var = actLocalMedias.n1;
                if (ze9Var != null) {
                    contentHeight = actLocalMedias.j1.getContentHeight() + ((View) ze9Var.c).getHeight();
                } else {
                    contentHeight = actLocalMedias.j1.getContentHeight();
                }
            } else {
                contentHeight = iA;
            }
        }
        Rect rect = new Rect(nsfVar.b(), nsfVar.d(), nsfVar.c(), contentHeight);
        se9 se9Var = frgLocalVideo.N1;
        if (se9Var != null) {
            se9Var.A(rect);
        }
        return nsfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.d38, defpackage.e38
    public int a(Object obj) {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                try {
                    return ((o28) obj).c((vu5) this.b) ? 1 : 0;
                } catch (MediaCodecUtil$DecoderQueryException unused) {
                    return -1;
                }
            default:
                p28 p28Var = (p28) obj;
                p28Var.getClass();
                xu5 xu5Var = (xu5) this.b;
                String str = xu5Var.n;
                String str2 = p28Var.b;
                return ((str2.equals(str) || str2.equals(g38.b(xu5Var))) == true && p28Var.c(xu5Var, false)) ? 1 : 0;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        int i = 0;
        Object obj2 = this.b;
        switch (this.a) {
            case 3:
                xi4 xi4Var = (xi4) obj;
                FrgMediaSettings frgMediaSettings = (FrgMediaSettings) obj2;
                if (frgMediaSettings.C1 == null) {
                    frgMediaSettings.C1 = new n83();
                }
                frgMediaSettings.C1.a(xi4Var);
                break;
            case 10:
                ((jk0) obj2).c((List) obj);
                break;
            case 11:
                udd.u("cl7", (Throwable) obj, "loadThumbnail: %d, thumbnailUri validate error", Long.valueOf(((cl7) obj2).X.b));
                break;
            case 23:
                ((qza) obj).m((Surface) obj2);
                break;
            case 26:
                ((mn8) obj2).L(((Integer) obj).intValue());
                break;
            case 28:
                p10 p10Var = (p10) obj;
                vw6 vw6Var = p10Var.b;
                if (vw6Var != null) {
                    uw6 uw6Var = new uw6();
                    uw6Var.a = vw6Var.a;
                    uw6Var.b = vw6Var.b;
                    ((of3) obj2).accept(uw6Var);
                    p10Var.b = new vw6(uw6Var);
                    break;
                }
                break;
            default:
                p10 p10Var2 = (p10) obj;
                long jM = ((j2b) ((to8) obj2).c).a.m();
                for (int i2 = 0; i2 < p10Var2.b(); i2++) {
                    urd.N(p10Var2, p10Var2.d(i2).q, new f00(jM, i));
                }
                break;
        }
    }

    @Override // defpackage.e26, defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        noe noeVar = (noe) obj;
        ((ny5) this.b).getClass();
        return noeVar;
    }

    @Override // defpackage.igb
    public void b() {
        j8e j8eVar = ((FrgAttachPhoto) this.b).Q1;
        if (j8eVar != null) {
            tic.b((c97) j8eVar.o);
            Iterator it = ((List) j8eVar.b).iterator();
            while (it.hasNext()) {
                ((oy) it.next()).a();
            }
        }
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) throws RemoteException {
        switch (this.a) {
            case 19:
                nn6 nn6Var = o48Var.w;
                r38 r38Var = o48Var.a;
                if (nn6Var != null) {
                    ez3.A("Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    r38Var.release();
                    break;
                } else {
                    sd3 sd3Var = (sd3) this.b;
                    o48Var.w = sd3Var.c;
                    o48Var.q = sd3Var.e;
                    eya eyaVar = sd3Var.f;
                    o48Var.r = eyaVar;
                    eya eyaVar2 = sd3Var.g;
                    o48Var.s = eyaVar2;
                    eya eyaVarI = o48.i(eyaVar, eyaVar2);
                    o48Var.t = eyaVarI;
                    ws6 ws6Var = sd3Var.k;
                    o48Var.o = ws6Var;
                    o48Var.p = t33.a(ws6Var, o48Var.q, eyaVarI);
                    o48Var.n = sd3Var.j;
                    try {
                        sd3Var.c.asBinder().linkToDeath(o48Var.g, 0);
                        m3d m3dVar = o48Var.e;
                        o48Var.k = new m3d(m3dVar.a.a(), sd3Var.a, sd3Var.b, m3dVar.a.getPackageName(), sd3Var.c, sd3Var.h);
                        r38Var.j();
                        break;
                    } catch (RemoteException unused) {
                        r38Var.release();
                        return;
                    }
                }
            default:
                if (o48Var.isConnected() && o48Var.j.isEmpty()) {
                    n2d n2dVar = o48Var.n.c;
                    long j = n2dVar.c;
                    n2d n2dVar2 = (n2d) this.b;
                    if (j < n2dVar2.c && am7.b(n2dVar2, n2dVar)) {
                        o48Var.n = o48Var.n.j(n2dVar2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.ou9
    public void d(at9 at9Var) throws IllegalArgumentException {
        kk7 kk7Var = (kk7) this.b;
        u2f u2fVar = kk7Var.e;
        if (u2fVar == null) {
            if (at9Var.h()) {
                return;
            }
            Throwable illegalStateException = new IllegalStateException("Video content can't be null");
            if (at9Var.e(illegalStateException)) {
                return;
            }
            xs7.F(illegalStateException);
            return;
        }
        kk7Var.h.setDataSource(u2fVar.l().getPath());
        try {
            kk7Var.j = Long.parseLong(kk7Var.h.extractMetadata(9));
        } catch (Exception e) {
            udd.s("kk7", "Can'e extract duration", e);
            kk7Var.j = ((jj0) kk7Var.e).a;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kk7Var.i && !at9Var.h(); i++) {
            Bitmap scaledFrameAtTime = kk7Var.h.getScaledFrameAtTime((kk7Var.j / kk7Var.i) * i * 1000, 2, kk7Var.c, kk7Var.d);
            if (!at9Var.h()) {
                arrayList.add(scaledFrameAtTime);
                at9Var.c(arrayList);
            }
        }
    }

    @Override // defpackage.ar7
    public void e() {
        gr7 gr7Var = (gr7) this.b;
        ((OneMeDraweeView) gr7Var.a.b).setVisibility(8);
        if (gr7Var.c) {
            gr7Var.o = true;
        }
    }

    public boolean f(mv4 mv4Var, int i, Bundle bundle) {
        up3 nfcVar;
        Object obj = this.b;
        switch (this.a) {
            case 6:
                if ((i & 1) != 0) {
                    try {
                        ((lv1) mv4Var.b).H();
                        InputContentInfo inputContentInfo = (InputContentInfo) ((lv1) mv4Var.b).b;
                        bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                        bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
                    } catch (Exception unused) {
                        return false;
                    }
                }
                ClipDescription description = ((InputContentInfo) ((lv1) mv4Var.b).b).getDescription();
                lv1 lv1Var = (lv1) mv4Var.b;
                ClipData clipData = new ClipData(description, new ClipData.Item(((InputContentInfo) lv1Var.b).getContentUri()));
                if (Build.VERSION.SDK_INT >= 31) {
                    nfcVar = new nfc(clipData, 2);
                } else {
                    vp3 vp3Var = new vp3();
                    vp3Var.b = clipData;
                    vp3Var.c = 2;
                    nfcVar = vp3Var;
                }
                nfcVar.c(((InputContentInfo) lv1Var.b).getLinkUri());
                nfcVar.setExtras(bundle);
                return eaf.g((View) obj, nfcVar.build()) == null;
            default:
                int i2 = MessageComposeEditText.A0;
                ((MessageComposeEditText) obj).getClass();
                return false;
        }
    }

    @Override // defpackage.je8
    public void g(qza qzaVar, ic8 ic8Var) {
        ((nf3) this.b).accept(qzaVar);
    }

    @Override // defpackage.r3e
    public Object get() {
        s98 s98Var = (s98) this.b;
        s98Var.getClass();
        return s98Var.m(t98.o, new z40(true, false, true));
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        Object obj = this.b;
        switch (this.a) {
            case 22:
                return cd8Var.k(ic8Var, (e8c) ((ws6) obj));
            default:
                bs6 bs6Var = bs6.b;
                if (!cd8Var.i()) {
                    ((je8) obj).g(cd8Var.s, ic8Var);
                    me8.M0(ic8Var, i, new p2d(0));
                }
                return bs6.b;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        vy6 vy6Var = (vy6) this.b;
        vy6Var.getClass();
        ArrayList arrayList = new ArrayList();
        vb5 vb5VarC = vy6Var.c("https://www.instagram.com/p/%s/", ihdVar);
        if (vb5VarC == null) {
            vb5VarC = vy6Var.c("https://www.instagram.com/p/%s/embed/", ihdVar);
        }
        if (vb5VarC != null) {
            arrayList.add(vb5VarC);
        }
        if (ihdVar.h()) {
            return;
        }
        if (arrayList.isEmpty()) {
            ihdVar.onError(new FetcherException(4, "Failed to fetch instagram video"));
        } else {
            ihdVar.a(new xb5("Instagram", arrayList));
        }
    }

    @Override // defpackage.cr3
    public Object l(Task task) throws IOException {
        Object obj;
        ((mif) this.b).getClass();
        n6g n6gVar = (n6g) task;
        synchronized (n6gVar.a) {
            a24.q("Task is not yet complete", n6gVar.c);
            if (n6gVar.d) {
                throw new CancellationException("Task is already canceled.");
            }
            if (IOException.class.isInstance(n6gVar.f)) {
                throw ((Throwable) IOException.class.cast(n6gVar.f));
            }
            Exception exc = n6gVar.f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            obj = n6gVar.e;
        }
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null || (string = bundle.getString("unregistered")) != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if ("RST".equals(string2)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string2 != null) {
            throw new IOException(string2);
        }
        bundle.toString();
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return ((Locale) obj).getLanguage().equals(((Locale) this.b).getLanguage());
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        b2b b2bVar = (b2b) this.b;
        b2bVar.getClass();
        pa2.A().execute(new zo5(b2bVar, 12, sn1Var));
        return b2bVar + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    @Override // defpackage.x1b
    /* renamed from: apply */
    public boolean mo2apply(Object obj) {
        return ((ov0) obj).a((Uri) this.b);
    }
}
