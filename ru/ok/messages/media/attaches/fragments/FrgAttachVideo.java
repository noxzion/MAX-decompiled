package ru.ok.messages.media.attaches.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.fragment.app.b;
import defpackage.a06;
import defpackage.a1e;
import defpackage.ad5;
import defpackage.ajb;
import defpackage.al7;
import defpackage.at7;
import defpackage.bd;
import defpackage.be8;
import defpackage.bsb;
import defpackage.c97;
import defpackage.che;
import defpackage.cic;
import defpackage.duf;
import defpackage.eaf;
import defpackage.ed9;
import defpackage.ete;
import defpackage.fd9;
import defpackage.g10;
import defpackage.g15;
import defpackage.ge9;
import defpackage.gy9;
import defpackage.hhd;
import defpackage.hlb;
import defpackage.i22;
import defpackage.j2b;
import defpackage.j8e;
import defpackage.js;
import defpackage.k93;
import defpackage.kva;
import defpackage.l8f;
import defpackage.luf;
import defpackage.m00;
import defpackage.mbe;
import defpackage.mcf;
import defpackage.mg;
import defpackage.mg5;
import defpackage.mif;
import defpackage.n10;
import defpackage.nqc;
import defpackage.o10;
import defpackage.o2a;
import defpackage.o2f;
import defpackage.oa7;
import defpackage.ooe;
import defpackage.ove;
import defpackage.pk;
import defpackage.poe;
import defpackage.q98;
import defpackage.qjb;
import defpackage.qzf;
import defpackage.r06;
import defpackage.r10;
import defpackage.r1g;
import defpackage.r4a;
import defpackage.r5;
import defpackage.r98;
import defpackage.rjb;
import defpackage.ry;
import defpackage.s06;
import defpackage.s5;
import defpackage.se9;
import defpackage.swb;
import defpackage.t06;
import defpackage.t9f;
import defpackage.tf4;
import defpackage.tic;
import defpackage.to8;
import defpackage.u06;
import defpackage.u10;
import defpackage.u2f;
import defpackage.udd;
import defpackage.uj6;
import defpackage.ujb;
import defpackage.urd;
import defpackage.v06;
import defpackage.vl;
import defpackage.vo8;
import defpackage.xhe;
import defpackage.xs7;
import defpackage.xy3;
import defpackage.xy6;
import defpackage.y7;
import defpackage.yqb;
import defpackage.yr;
import defpackage.zrb;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.http.HttpStatus;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.video.widgets.PinchToZoomVideoViewWrapper;
import ru.ok.messages.video.widgets.VideoView;
import ru.ok.messages.views.dialogs.ConfirmationDialog;
import ru.ok.messages.views.dialogs.FrgDlgAudioTracksPicker;
import ru.ok.messages.views.dialogs.VideoQualityPickerDialog;
import ru.ok.messages.views.widgets.SlideOutLayout;
import ru.ok.messages.views.widgets.VideoThumbnailView;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public class FrgAttachVideo extends FrgAttachView implements ed9 {
    public Map M1;
    public ImageButton N1;
    public u10 O1;
    public q98 P1;
    public se9 Q1;
    public fd9 R1;
    public VideoThumbnailView S1;
    public j8e T1;
    public bd U1;
    public ad5 V1;

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView
    public final void D1() {
        L1();
    }

    public final void E1() {
        if (this.H1.i()) {
            this.u1.n().t(this.G1.a, this.H1.q, new be8(14));
        }
        r1().J1 = new s06(this, 3);
        j8e j8eVarA = ((ry) ((o2a) vl.b()).getAccessor().c(ry.class)).a(this.H1);
        this.T1 = j8eVarA;
        j8eVarA.G(new s06(this, 1), new s06(this, 2));
    }

    public final void F1(boolean z) {
        if (z) {
            a06.H(0, e0(), i0(cic.j3));
        } else if (urd.k(e0())) {
            E1();
        } else {
            urd.I(this, urd.v(), 110);
        }
    }

    public final void G1() {
        K1();
        H1();
        if (ete.Q(this.H1)) {
            return;
        }
        k93 k93Var = (k93) this.t1.b;
        se9 se9Var = this.Q1;
        q98 q98Var = this.P1;
        o2a o2aVar = (o2a) k93Var;
        l8f l8fVarS = o2aVar.s();
        mbe mbeVarQ = o2aVar.q();
        oa7 oa7Var = (oa7) o2aVar.getAccessor().c(oa7.class);
        r10 r10VarD = o2aVar.d();
        to8 to8VarL = o2aVar.l();
        j2b j2bVarN = o2aVar.n();
        g15 g15VarG = o2aVar.g();
        tf4 tf4VarF = o2aVar.f();
        v06 v06VarV1 = s1();
        this.R1 = new fd9(se9Var, q98Var, l8fVarS, mbeVarQ, oa7Var, r10VarD, to8VarL, j2bVarN, this, g15VarG, tf4VarF, v06VarV1 == null ? true : ((ActAttachesView) v06VarV1).f1, false);
        ((View) this.Q1.c).setVisibility(0);
        VideoThumbnailView videoThumbnailView = this.S1;
        if (videoThumbnailView != null) {
            videoThumbnailView.setVisibility(8);
        }
        i22 i22VarU1 = u1();
        long j = i22VarU1 != null ? i22VarU1.b.a : 0L;
        udd.p("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "Bind %s", this.H1.q);
        this.R1.Z1(this.H1, j, this.G1.a, 4, false);
    }

    @Override // defpackage.ed9
    public final void H() {
    }

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        v06 v06VarV1;
        MenuItem menuItemG;
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            o1();
        } else if (itemId != yqb.menu_attachments__open_all_media) {
            long j = 0;
            if (itemId == yqb.menu_attachments__forward) {
                v06 v06VarV12 = s1();
                if (v06VarV12 != null) {
                    ((ActAttachesView) v06VarV12).q1.s(this.G1, 0L);
                }
            } else if (itemId == yqb.menu_attachments__share) {
                if (this.s1) {
                    if (this.H1.i()) {
                        duf dufVarN = xs7.n(this.H1);
                        String str = (String) dufVarN.a;
                        if (str != null) {
                            swb.O(e0(), str);
                        } else {
                            File file = (File) dufVarN.b;
                            if (file == null) {
                                Boolean bool = (Boolean) dufVarN.c;
                                if (bool != null) {
                                    F1(bool.booleanValue());
                                }
                            } else if (urd.k(e0())) {
                                swb.P(c0(), file, ((o2a) ((k93) this.t1.b)).h());
                            } else {
                                urd.I(this, urd.v(), 112);
                            }
                        }
                    } else if (ete.L(this.H1)) {
                        F1(false);
                    }
                }
            } else if (itemId == yqb.menu_attach_video__download) {
                J1();
            } else if (itemId == yqb.menu_attach_video__download_cancel) {
                this.u1.n().u(this.G1.a, this.H1.q, g10.b);
                M1();
            } else if (itemId == yqb.menu_attachments__to_pip_mode) {
                Context contextE0 = e0();
                String[] strArr = urd.c;
                if (contextE0 == null ? false : Settings.canDrawOverlays(contextE0)) {
                    I1(false);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putInt("ru.ok.tamtam.extra.CONTENT_RES_ID", cic.N1);
                    bundle.putInt("ru.ok.tamtam.extra.POSITIVE_TEXT_RES_ID", cic.X1);
                    bundle.putInt("ru.ok.tamtam.extra.NEGATIVE_TEXT_RES_ID", cic.V1);
                    ConfirmationDialog confirmationDialog = new ConfirmationDialog();
                    confirmationDialog.Y0(bundle);
                    confirmationDialog.c1(HttpStatus.SC_SWITCHING_PROTOCOLS, this);
                    confirmationDialog.l1(this.J0, "ru.ok.messages.views.dialogs.ConfirmationDialog");
                }
            } else if (itemId == yqb.menu_attachments__open_in) {
                if (ete.L(this.H1)) {
                    this.V1.b(this.G1, this.H1, this, true, false, 4);
                } else if (this.H1.i()) {
                    swb.I(c0(), this.H1.d.h);
                }
            } else if (itemId != yqb.menu_attach_video__go_to_message) {
                if (itemId == yqb.menu_attachments__rotate_screen) {
                    C1();
                } else if (itemId == yqb.menu_attach_video__audio_tracks) {
                    udd.q("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "Open audio tracks");
                    fd9 fd9Var = this.R1;
                    if (fd9Var != null) {
                        List listA2 = fd9Var.a2();
                        if (listA2.size() < 2) {
                            ((r4a) ((o2a) ((k93) this.t1.b)).g()).c(new HandledException(new IllegalStateException("Audio tracks count less then 2")), true);
                            mif mifVarW1 = w1();
                            if (mifVarW1 != null && (menuItemG = mifVarW1.g(yqb.menu_attach_video__audio_tracks)) != null) {
                                menuItemG.setVisible(false);
                            }
                        } else {
                            this.U1.d(listA2.size(), "OPEN_AUDIO_TRACKS_DIALOG");
                            this.R1.l2();
                            ooe ooeVarD = ((al7) this.R1.c).d();
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(listA2);
                            Bundle bundle2 = new Bundle();
                            bundle2.putParcelableArrayList("ru.ok.tamtam.extra.AUDIO_TRACKS", arrayList);
                            bundle2.putParcelable("ru.ok.tamtam.extra.CURRENT_AUDIO_TRACK", ooeVarD);
                            FrgDlgAudioTracksPicker frgDlgAudioTracksPicker = new FrgDlgAudioTracksPicker();
                            frgDlgAudioTracksPicker.Y0(bundle2);
                            frgDlgAudioTracksPicker.l1(d0(), "ru.ok.messages.views.dialogs.FrgDlgAudioTracksPicker");
                        }
                    }
                } else if (itemId == yqb.menu_attach_video__send_video && (v06VarV1 = s1()) != null) {
                    if (this.H1.i()) {
                        j = this.H1.d.a;
                    } else if (ete.L(this.H1)) {
                        j = this.H1.j.a;
                    }
                    ((ActAttachesView) v06VarV1).q1.s(this.G1, j);
                }
            }
        } else if (h1() != null) {
            b bVarC0 = c0();
            long j2 = this.G1.a.x0;
            int i = s5.Y0;
            Intent intent = new Intent(bVarC0, (Class<?>) s5.class);
            intent.addFlags(67108864);
            intent.putExtra("ru.ok.tamtam.extra.CHAT_ID", j2);
            bVarC0.startActivity(intent);
            f1();
        }
        return true;
    }

    public final void H1() {
        if (this.R1 == null) {
            return;
        }
        udd.p("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "Release %s", this.H1.q);
        this.R1.l1(false);
        this.R1 = null;
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void I0() {
        super.I0();
        j8e j8eVar = this.T1;
        if (j8eVar != null) {
            tic.b((c97) j8eVar.o);
        }
        H1();
    }

    public final void I1(boolean z) {
        VideoView videoView = this.Q1.Y;
        Rect rect = mcf.a;
        mcf.d(rect, videoView);
        fd9 fd9Var = this.R1;
        if (fd9Var != null) {
            fd9Var.F1();
            m00 m00VarJ = this.H1.j();
            urd.K(m00VarJ, this.R1.k(), this.R1.c(), this.R1.c0());
            this.H1 = m00VarJ.a();
        }
        H1();
        ((o2a) ((k93) this.t1.b)).k().y0.d(e0(), u1(), this.G1, this.H1, rect, !z);
        if (z) {
            b bVarC0 = c0();
            if (bVarC0 != null) {
                bVarC0.finish();
                bVarC0.overridePendingTransition(0, hlb.fullscreen_to_pip);
                return;
            }
            return;
        }
        if (((o2a) ((k93) this.t1.b)).c().h()) {
            if (this.S1 != null) {
                ((o2a) ((k93) this.t1.b)).c().g(this.S1);
            }
            se9 se9Var = this.Q1;
            if (se9Var != null && ((View) se9Var.c) != null) {
                ((o2a) ((k93) this.t1.b)).c().g((View) this.Q1.c);
            }
        }
        at7.Q(new r06(this, 2), 400L);
    }

    public final void J1() {
        if (this.H1.i()) {
            if (!urd.k(e0())) {
                urd.I(this, urd.v(), 111);
                return;
            }
            ((o2a) ((k93) this.t1.b)).b().f("EXO_VIDEO_DOWNLOAD");
            this.u1.n().t(this.G1.a, this.H1.q, new be8(14));
            this.u1.n().u(this.G1.a, this.H1.q, g10.X);
            i22 i22VarU1 = u1();
            pk pkVarC = this.u1.c();
            o10 o10Var = this.H1;
            n10 n10Var = o10Var.d;
            long j = n10Var.a;
            long j2 = i22VarU1.b.a;
            vo8 vo8Var = this.G1.a;
            ((gy9) pkVarC).M(true, j, j2, vo8Var.c, vo8Var.b, o10Var.q, true, true, n10Var.m);
            M1();
        }
    }

    @Override // defpackage.ed9
    public final void K() {
        M1();
    }

    public final void K1() {
        if (!ete.Q(this.H1) || this.I1) {
            this.N1.setVisibility(8);
            return;
        }
        this.O1.setLevel((int) (this.H1.p * 100.0f));
        this.N1.setVisibility(0);
        VideoThumbnailView videoThumbnailView = this.S1;
        if (videoThumbnailView != null) {
            videoThumbnailView.setVisibility(0);
        }
        fd9 fd9Var = this.R1;
        if (fd9Var == null || !fd9Var.a()) {
            return;
        }
        this.R1.pause();
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        j8e j8eVar = this.T1;
        if (j8eVar != null) {
            j8eVar.G(new s06(this, 1), new s06(this, 2));
        }
        L1();
    }

    public final void L1() {
        if (this.R1 == null) {
            return;
        }
        if (s1() != null) {
            v06 v06VarV1 = s1();
            if ((v06VarV1 == null ? true : ((ActAttachesView) v06VarV1).f1) && !ete.Q(this.H1)) {
                this.R1.k1(true);
                return;
            }
        }
        this.R1.k1(false);
    }

    @Override // defpackage.ed9
    public final void M() {
        fd9 fd9Var = this.R1;
        if (fd9Var == null) {
            return;
        }
        fd9Var.l2();
        al7 al7Var = (al7) this.R1.c;
        List<poe> listEmptyList = al7Var.f == null ? Collections.emptyList() : (List) al7Var.b.b.o;
        al7 al7Var2 = (al7) this.R1.c;
        poe poeVarJ = al7Var2.f == null ? poe.c : al7Var2.b.b.j();
        HashMap map = new HashMap();
        for (poe poeVar : listEmptyList) {
            ooe ooeVar = poeVar.a;
            qjb qjbVarW = ete.W(ooeVar.o, ooeVar.X);
            map.put(poeVar, new rjb(qjbVarW, qjbVarW.c, qjbVarW.o, qjbVarW.X, 0L, false));
        }
        this.M1 = new yr(0);
        for (Map.Entry entry : map.entrySet()) {
            this.M1.put((poe) entry.getKey(), (rjb) entry.getValue());
        }
        qjb qjbVar = poeVarJ != poe.c ? ((rjb) this.M1.get(poeVarJ)).a : null;
        u2f u2fVar = ((al7) this.R1.c).f;
        if (u2fVar != null && !(u2fVar instanceof xy3)) {
            boolean z = u2fVar instanceof uj6;
        }
        VideoQualityPickerDialog.o1(new ArrayList(this.M1.values()), qjbVar, false).l1(d0(), "ru.ok.messages.media.attaches.fragments.FrgAttachVideo");
        d0().f0("VideoQualityPickerDialog:result:request", this, new o2f(new qzf(4), new u06(this, map), 1));
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        j8e j8eVar = this.T1;
        if (j8eVar != null) {
            bundle.putStringArrayList("ru.ok.tamtam.extra.SHARE_DOWNLOAD_OBSERVER", (ArrayList) j8eVar.c);
        }
        ad5 ad5Var = this.V1;
        if (ad5Var != null) {
            long j = ad5Var.h;
            if (j != 0) {
                bundle.putLong("ru.ok.tamtam.extra.FILE_DOWNLOAD_REQUEST_ID", j);
            }
            if (!r1g.p(ad5Var.j)) {
                bundle.putString("ru.ok.tamtam.extra.FILE_TO_OPEN_FILE_ATTACH_ID", ad5Var.j);
                bundle.putBoolean("ru.ok.tamtam.extra.TO_OPEN_FILE_ON_FINISH_DOWNLOAD", ad5Var.k);
            }
            int i = ad5Var.l;
            if (i != 0) {
                bundle.putInt("ru.ok.tamtam.extra.FILE_TO_OPEN_CLICK_SOURCE", i);
            }
            long j2 = ad5Var.i;
            if (j2 != 0) {
                bundle.putLong("ru.ok.tamtam.extra.SHARED_FILE_MESSAGE_ID", j2);
            }
            if (ad5Var.m) {
                bundle.putBoolean("ru.ok.tamtam.extra.FILE_TO_OPEN_IN_APP", true);
            }
        }
        if (this.M1 != null) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            for (Map.Entry entry : this.M1.entrySet()) {
                arrayList.add((poe) entry.getKey());
                arrayList2.add(new ujb((rjb) entry.getValue()));
            }
            bundle.putParcelableArrayList("ru.ok.tamtam.extra.VIDEO_FORMATS", arrayList);
            bundle.putParcelableArrayList("ru.ok.tamtam.extra.QUALITIES", arrayList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M1() {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.media.attaches.fragments.FrgAttachVideo.M1():void");
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView, ru.ok.messages.views.fragments.FrgSlideOut, defpackage.ojd
    public final void N(int i) {
        at7.Q(new r06(this, 1), 500L);
        super.N(i);
    }

    @Override // defpackage.ee9
    public final void T() {
        v06 v06VarV1 = s1();
        if (v06VarV1 != null) {
            ((ActAttachesView) v06VarV1).e();
        }
    }

    @Override // defpackage.ee9
    public final void X() {
        v06 v06VarV1 = s1();
        if (v06VarV1 == null) {
            return;
        }
        ((ActAttachesView) v06VarV1).c(true, true, false);
    }

    @Override // defpackage.ee9
    public final void Y(Throwable th) {
        Context contextE0 = e0();
        if (contextE0 != null) {
            a06.H(0, contextE0, che.b(contextE0, th));
        }
    }

    @Override // defpackage.ed9
    public final void g(String str) {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void j1() {
        fd9 fd9Var = this.R1;
        if (fd9Var == null) {
            return;
        }
        ge9 ge9Var = (ge9) fd9Var.b;
        if (ge9Var instanceof xhe) {
            ((xhe) ge9Var).c();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean l1() {
        return this.s1;
    }

    @Override // defpackage.ed9
    public final void m() {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
        if (i2 != -1) {
            if (i == 102) {
                Context contextE0 = e0();
                String[] strArr = urd.c;
                if (contextE0 == null ? false : Settings.canDrawOverlays(contextE0)) {
                    I1(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 101) {
            if (i == 102) {
                I1(true);
            }
        } else {
            String[] strArr2 = urd.c;
            e1(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + e0().getPackageName())), HttpStatus.SC_PROCESSING, null);
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final boolean o1() {
        r5 r5VarH1 = h1();
        if (r5VarH1 == null) {
            return false;
        }
        at7.Q(new r06(this, 1), 400L);
        if (this.J1) {
            y7.a(r5VarH1);
            return true;
        }
        r5VarH1.finish();
        return true;
    }

    @Override // androidx.fragment.app.a, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.W0 = true;
        PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.Q1.Z;
        pinchToZoomVideoViewWrapper.c = kva.b;
        pinchToZoomVideoViewWrapper.w0 = 1.0f;
    }

    @a1e
    public void onEvent(ove oveVar) {
        if (oveVar.c == this.G1.a.b) {
            x1(oveVar, new t06(this, 0));
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void p1(int i, String[] strArr, int[] iArr) {
        if (i == 110) {
            if (urd.S(this, strArr, iArr, urd.v(), cic.g2, cic.d2)) {
                View view = this.Y0;
                if (view != null) {
                    view.post(new r06(this, 0));
                }
                E1();
                return;
            }
            return;
        }
        if (i == 111) {
            if (urd.S(this, strArr, iArr, urd.v(), cic.f2, cic.d2)) {
                J1();
            }
        } else if (i == 112 && urd.S(this, strArr, iArr, urd.v(), cic.g2, cic.d2)) {
            duf dufVarN = xs7.n(this.H1);
            swb.P(c0(), (File) dufVarN.b, ((o2a) ((k93) this.t1.b)).h());
        }
    }

    @Override // defpackage.ed9
    public final void q(boolean z) {
        v06 v06VarV1 = s1();
        if (v06VarV1 == null) {
            return;
        }
        ((ActAttachesView) v06VarV1).c(z, true, false);
    }

    @Override // defpackage.ed9
    public final void r() {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        A1();
        if (ete.L(this.H1)) {
            bd bdVarB = this.u1.b();
            luf lufVarU = this.u1.u();
            mg5 mg5Var = (mg5) this.u1.j();
            Context contextE0 = e0();
            if (this.B1 == null) {
                this.B1 = new ajb();
            }
            ad5 ad5Var = new ad5(bdVarB, lufVarU, mg5Var, contextE0, this, this.B1, ((o2a) ((k93) this.t1.b)).l());
            this.V1 = ad5Var;
            ((nqc) ad5Var.b).e().d(ad5Var);
            if (bundle != null) {
                ad5Var.h = bundle.getLong("ru.ok.tamtam.extra.FILE_DOWNLOAD_REQUEST_ID", 0L);
                ad5Var.j = bundle.getString("ru.ok.tamtam.extra.FILE_TO_OPEN_FILE_ATTACH_ID", null);
                ad5Var.k = bundle.getBoolean("ru.ok.tamtam.extra.TO_OPEN_FILE_ON_FINISH_DOWNLOAD", false);
                ad5Var.l = bundle.getInt("ru.ok.tamtam.extra.FILE_TO_OPEN_CLICK_SOURCE", 0);
                ad5Var.m = bundle.getBoolean("ru.ok.tamtam.extra.FILE_TO_OPEN_IN_APP", false);
                ad5Var.i = bundle.getLong("ru.ok.tamtam.extra.SHARED_FILE_MESSAGE_ID", 0L);
            }
            this.V1.d = this;
        }
        this.U1 = ((o2a) ((k93) this.t1.b)).b();
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView, androidx.fragment.app.a
    public final void x0(Menu menu, MenuInflater menuInflater) {
        MenuItem menuItemG;
        if (this.G1.a.r() || this.Z.getBoolean("ru.ok.tamtam.extra.COMPAT_MODE", false)) {
            return;
        }
        menu.clear();
        menuInflater.inflate(bsb.menu_attach_video, menu);
        js.b(this.v1, menu, null);
        M1();
        mif mifVarW1 = w1();
        i22 i22VarU1 = u1();
        if ((this.G1.a.A() || i22VarU1 == null) && mifVarW1 != null && (menuItemG = mifVarW1.g(yqb.menu_attachments__open_all_media)) != null) {
            menuItemG.setVisible(false);
        }
        super.x0(menu, menuInflater);
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        View view2;
        View viewInflate = layoutInflater.inflate(zrb.frg_video_view, viewGroup, false);
        at7.i(viewInflate.findViewById(yqb.frg_video_view__rl_root), new t06(this, 1));
        xy6.c(viewInflate);
        k93 k93Var = (k93) this.t1.b;
        this.P1 = ((r98) c0()).b();
        o2a o2aVar = (o2a) k93Var;
        this.Q1 = new se9(e0(), viewInflate.findViewById(yqb.frg_video_view__player), o2aVar.c(), o2aVar.b());
        if (this.J1 && bundle == null && !ete.Q(this.H1)) {
            se9 se9Var = this.Q1;
            q98 q98Var = this.P1;
            l8f l8fVarS = o2aVar.s();
            mbe mbeVarQ = o2aVar.q();
            oa7 oa7Var = (oa7) o2aVar.getAccessor().c(oa7.class);
            r10 r10VarD = o2aVar.d();
            to8 to8VarL = o2aVar.l();
            j2b j2bVarN = o2aVar.n();
            g15 g15VarG = o2aVar.g();
            tf4 tf4VarF = o2aVar.f();
            v06 v06VarV1 = s1();
            view = viewInflate;
            this.R1 = new fd9(se9Var, q98Var, l8fVarS, mbeVarQ, oa7Var, r10VarD, to8VarL, j2bVarN, this, g15VarG, tf4VarF, v06VarV1 == null ? true : ((ActAttachesView) v06VarV1).f1, false);
            i22 i22VarU1 = u1();
            this.R1.Z1(this.H1, i22VarU1 != null ? i22VarU1.b.a : 0L, this.G1.a, 4, true);
            udd.p("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "Bind %s", this.H1.q);
            view2 = ete.a0(o2aVar.n(), this.H1) ? this.Q1.H0 : this.Q1.A0;
        } else {
            view = viewInflate;
            view.findViewById(yqb.frg_video_view__player).setVisibility(8);
            this.S1 = (VideoThumbnailView) view.findViewById(yqb.frg_video_view__vt_transition);
            this.S1.o(ete.L(this.H1) ? this.H1.j.d.d : this.H1.d, o2aVar.d().a(this.H1));
            view2 = this.S1;
        }
        B1((SlideOutLayout) view, view2);
        this.N1 = (ImageButton) view.findViewById(yqb.frg_video_view__btn_cancel);
        u10 u10Var = new u10(e0());
        this.O1 = u10Var;
        this.N1.setImageDrawable(u10Var);
        at7.i(this.N1, new t06(this, 2));
        View view3 = view;
        if (bundle != null) {
            this.T1 = hhd.N((ry) o2aVar.getAccessor().c(ry.class), bundle, "ru.ok.tamtam.extra.SHARE_DOWNLOAD_OBSERVER");
        }
        if (bundle != null && this.M1 == null) {
            this.M1 = new HashMap();
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("ru.ok.tamtam.extra.VIDEO_FORMATS");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("ru.ok.tamtam.extra.QUALITIES");
            if (parcelableArrayList != null && parcelableArrayList2 != null) {
                for (int i = 0; i < parcelableArrayList.size(); i++) {
                    this.M1.put((poe) parcelableArrayList.get(i), ((ujb) parcelableArrayList2.get(i)).a);
                }
            }
        }
        if (!this.I1) {
            s06 s06Var = new s06(this, 0);
            WeakHashMap weakHashMap = eaf.a;
            t9f.u(view3, s06Var);
            view3.post(new mg(view3, 4));
        }
        K1();
        return view3;
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView
    public final void y1(boolean z) {
        fd9 fd9Var = this.R1;
        if (fd9Var == null) {
            return;
        }
        if (!z) {
            fd9Var.l2();
        } else if (fd9Var.a()) {
            this.R1.j2();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void z0() {
        super.z0();
        ad5 ad5Var = this.V1;
        if (ad5Var != null) {
            ad5Var.d = null;
            ((nqc) ad5Var.b).e().f(ad5Var);
            tic.b(ad5Var.n);
            tic.b(ad5Var.o);
        }
        H1();
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView
    public final void z1(boolean z) {
    }
}
