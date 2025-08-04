package defpackage;

import android.graphics.Typeface;
import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.attaches.FileAttachView;
import ru.ok.messages.media.attaches.fragments.FrgAttachUnknown;
import ru.ok.messages.media.audio.AudioRecordView;
import ru.ok.messages.media.mediabar.FrgLocalVideo;
import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class f5 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.j6
    public final void run() {
        yia yiaVarL;
        xm8 xm8Var;
        t00 t00VarF;
        int i = 0;
        switch (this.a) {
            case 0:
                ActAttachesView actAttachesView = (ActAttachesView) this.b;
                v10 v10Var = actAttachesView.a1;
                if (v10Var == null || (yiaVarL = v10Var.l(actAttachesView.j1.getCurrentItem())) == null) {
                    return;
                }
                o10 o10Var = (o10) yiaVarL.a;
                actAttachesView.q1.s((xm8) yiaVarL.b, o10Var.f() ? o10Var.b.w0 : o10Var.i() ? o10Var.d.a : o10Var.c() ? o10Var.j.a : 0L);
                return;
            case 1:
                int i2 = AudioRecordView.S0;
                ((AudioRecordView) this.b).getClass();
                return;
            case 2:
                mg5 mg5Var = (mg5) ((zo0) this.b).a;
                mg5Var.getClass();
                File[] fileArrListFiles = mg5.g(mg5Var.b(), "botCommands").listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    udd.q("zo0", "deleteBotCommands: directory is empty");
                    return;
                }
                int length = fileArrListFiles.length;
                while (i < length) {
                    fileArrListFiles[i].delete();
                    i++;
                }
                return;
            case 3:
                uv0 uv0Var = (uv0) this.b;
                synchronized (uv0Var) {
                    uv0Var.j = null;
                }
                return;
            case 4:
                dm3 dm3Var = (dm3) this.b;
                cm3 cm3Var = dm3Var.N0.Z;
                if (cm3Var != null) {
                    av7 av7Var = dm3Var.M0;
                    Iterator it = ((Set) ((le9) cm3Var).a).iterator();
                    while (it.hasNext()) {
                        af9 af9Var = ((gd9) it.next()).o;
                        if (af9Var != null) {
                            af9Var.o(new bi0(av7Var, i));
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((oo3) this.b).b();
                return;
            case 6:
                ((Runnable) this.b).run();
                return;
            case 7:
                Typeface typeface = FileAttachView.b1;
                ((FileAttachView) this.b).getClass();
                throw null;
            case 8:
                v06 v06VarV1 = ((FrgAttachUnknown) this.b).s1();
                if (v06VarV1 != null) {
                    ((ActAttachesView) v06VarV1).e();
                    return;
                }
                return;
            case 9:
                i16 i16VarS1 = ((FrgLocalVideo) this.b).s1();
                if (i16VarS1 != null) {
                    i16VarS1.e();
                    return;
                }
                return;
            case 10:
                ((ki7) this.b).getClass();
                return;
            case 11:
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((zs8) this.b).d.set(false);
                return;
            case 13:
                md9 md9Var = (md9) this.b;
                md9Var.getClass();
                udd.n("md9", "Empty locations");
                te9 te9Var = (te9) ((ge9) md9Var.b);
                te9Var.A(false);
                te9Var.B(Collections.emptyList());
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((vd9) this.b).G0 = null;
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                udd.p("lud", "storeStickerSetsFromServer: success: %s", (Collection) this.b);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k3e k3eVar = (k3e) this.b;
                i22 i22VarB = k3eVar.c.B(k3eVar.n.a);
                k3eVar.n = i22VarB;
                if (i22VarB == null || (xm8Var = i22VarB.c) == null) {
                    return;
                }
                vo8 vo8Var = xm8Var.a;
                if (vo8Var.v() && System.currentTimeMillis() - vo8Var.o <= 60000 && (t00VarF = vo8Var.f()) != null) {
                    s00 s00Var = s00.c;
                    s00 s00Var2 = t00VarF.a;
                    if (s00Var2 == s00Var || s00Var2 == s00.o || s00Var2 == s00.b) {
                        k3eVar.d();
                        return;
                    }
                    return;
                }
                return;
            case LangUtils.HASH_SEED /* 17 */:
                yl9 yl9Var = (yl9) ((szc) ((bce) this.b).i.getValue()).j.get();
                yl9Var.getClass();
                k77 k77Var = yl9.b[0];
                ((di7) yl9Var.a.get()).getClass();
                return;
            case 18:
                ((xce) this.b).b(true);
                return;
            case 19:
                ((mif) this.b).getClass();
                return;
            case 20:
                udd.p("ewe", "putUploadInRepository: finished for upload=%s", (wve) this.b);
                return;
            case 21:
                udd.p("j3f", "removeFromRepository: success, conversionData = %s", (a3f) this.b);
                return;
            case 22:
                udd.p("j3f", "putConversionInRepository: success, videoConversion = %s", (z2f) this.b);
                return;
            default:
                VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = (VideoPlayerSeekBarPreview) this.b;
                tic.b(videoPlayerSeekBarPreview.y0);
                videoPlayerSeekBarPreview.c.a(false);
                return;
        }
        while (true) {
            vs7 vs7Var = (vs7) this.b;
            if (i >= vs7Var.m.size()) {
                ms7 ms7Var = vs7Var.h;
                if (ms7Var != null) {
                    ms7Var.g(vs7Var.q, vs7Var.m);
                    return;
                }
                return;
            }
            prc prcVar = (prc) vs7Var.m.get(i);
            if (prcVar.a == 1) {
                i22 i22VarB2 = vs7Var.a.B(prcVar.o.a);
                if (i22VarB2 == null || !i22VarB2.e0()) {
                    vs7Var.m.remove(i);
                } else {
                    vs7Var.m.set(i, new prc(1, null, prcVar.c, i22VarB2, null, null, 0L, null));
                }
            }
            i++;
        }
    }
}
