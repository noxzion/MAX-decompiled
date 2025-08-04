package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.profileedit.screens.memberpermissions.ProfileMemberPermissionsScreen;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.settings.privacy.ui.SettingMediaScreen;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import one.me.stickerspreview.StickerPreviewScreen;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import one.me.stickerssearch.StickersSearchScreen;
import one.me.stickersshowcase.StickersShowcaseScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes2.dex */
public final /* synthetic */ class kbb extends z8 implements i26 {
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kbb(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.w0 = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [sgc] */
    /* JADX WARN: Type inference failed for: r1v44, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.String] */
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws InterruptedException, IOException {
        i22 i22VarR;
        Object next;
        String str;
        switch (this.w0) {
            case 0:
                cw3 cw3Var = (cw3) obj;
                ubb ubbVar = (ubb) this.a;
                if (ubbVar.C0.compareAndSet(false, true) && (i22VarR = ubbVar.r()) != null) {
                    ubbVar.q(i22VarR);
                    boolean zF = hhd.f(cw3Var, aw3.a);
                    l05 l05Var = ubbVar.G0;
                    if (zF) {
                        taf.o(l05Var, new xab(new hge(l8a.d1), new hge(l8a.b1), Collections.singletonList(new kc3(j8a.N, new hge(l8a.a1), 3, false))));
                    } else {
                        if (!hhd.f(cw3Var, bw3.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        taf.o(l05Var, new xab(new hge(l8a.d1), new hge(l8a.c1), Collections.singletonList(new kc3(j8a.N, new hge(l8a.a1), 3, false))));
                    }
                }
                return jue.a;
            case 1:
                ucb ucbVar = (ucb) this.a;
                int i = ProfileMemberPermissionsScreen.o;
                ucbVar.E((List) obj);
                return jue.a;
            case 2:
                e8d e8dVar = (e8d) this.a;
                k77[] k77VarArr = SettingMediaScreen.Y;
                e8dVar.E((List) obj);
                return jue.a;
            case 3:
                v8d v8dVar = (v8d) this.a;
                k77[] k77VarArr2 = SettingsPrivacyScreen.Z;
                v8dVar.E((List) obj);
                return jue.a;
            case 4:
                hx6 hx6Var = (hx6) obj;
                vkd vkdVar = (vkd) this.a;
                vkdVar.getClass();
                if (hx6Var != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = ((jkd) hx6Var).L0.animate();
                    viewPropertyAnimatorAnimate.translationY(dh4.c().getDisplayMetrics().density * (-10.0f)).setDuration(200L).setInterpolator((AccelerateDecelerateInterpolator) vkdVar.b.getValue()).withEndAction(new sbc(viewPropertyAnimatorAnimate, 21, vkdVar)).start();
                }
                return jue.a;
            case 5:
                ktd ktdVar = (ktd) obj;
                StickerPreviewScreen stickerPreviewScreen = (StickerPreviewScreen) this.a;
                if (ktdVar == null) {
                    k77[] k77VarArr3 = StickerPreviewScreen.E0;
                    stickerPreviewScreen.getClass();
                } else {
                    er7 er7Var = stickerPreviewScreen.Z;
                    n0c n0cVar = stickerPreviewScreen.y0;
                    ebc ebcVar = stickerPreviewScreen.C0;
                    ebc ebcVar2 = stickerPreviewScreen.B0;
                    ebc ebcVar3 = stickerPreviewScreen.D0;
                    String str2 = ktdVar.Y;
                    if (str2 == null || str2.length() == 0) {
                        String str3 = ktdVar.X;
                        if (str3 == null || str3.length() == 0) {
                            tsd tsdVar = (tsd) ebcVar2.getValue();
                            jjd.f((FrameLayout) n0cVar.T0(stickerPreviewScreen, StickerPreviewScreen.E0[5]), tsdVar, -1);
                            tsdVar.a(ktdVar);
                            tsdVar.setVisibility(0);
                            if (ek8.L(ebcVar3)) {
                                ((cqf) ebcVar3.getValue()).setVisibility(8);
                            }
                            if (ek8.L(ebcVar)) {
                                ((gr7) ebcVar.getValue()).setVisibility(8);
                            }
                        } else {
                            gr7 gr7Var = (gr7) ebcVar.getValue();
                            jjd.f((FrameLayout) n0cVar.T0(stickerPreviewScreen, StickerPreviewScreen.E0[5]), gr7Var, -1);
                            gr7Var.a(ktdVar, a24.X(160 * dh4.c().getDisplayMetrics().density));
                            gr7Var.setVisibility(0);
                            gr7Var.b(er7Var);
                            if (ek8.L(ebcVar2)) {
                                ((tsd) ebcVar2.getValue()).setVisibility(8);
                            }
                            if (ek8.L(ebcVar3)) {
                                ((cqf) ebcVar3.getValue()).setVisibility(8);
                            }
                        }
                    } else {
                        cqf cqfVar = (cqf) ebcVar3.getValue();
                        jjd.f((FrameLayout) n0cVar.T0(stickerPreviewScreen, StickerPreviewScreen.E0[5]), cqfVar, -1);
                        cqfVar.a(ktdVar, a24.X(160 * dh4.c().getDisplayMetrics().density));
                        cqfVar.setVisibility(0);
                        cqfVar.b(er7Var);
                        if (ek8.L(ebcVar2)) {
                            ((tsd) ebcVar2.getValue()).setVisibility(8);
                        }
                        if (ek8.L(ebcVar)) {
                            ((gr7) ebcVar.getValue()).setVisibility(8);
                        }
                    }
                    k77[] k77VarArr4 = StickerPreviewScreen.E0;
                    k77 k77Var = k77VarArr4[6];
                    n0c n0cVar2 = stickerPreviewScreen.z0;
                    xn6 xn6Var = (xn6) n0cVar2.T0(stickerPreviewScreen, k77Var);
                    boolean z = ktdVar.z0;
                    xn6Var.setIcon(z ? phc.L : phc.K);
                    ((xn6) n0cVar2.T0(stickerPreviewScreen, k77VarArr4[6])).setLabel(z ? nca.c : nca.a);
                }
                return jue.a;
            case 6:
                nea neaVar = (nea) this.a;
                k77[] k77VarArr5 = StickerPreviewScreen.E0;
                neaVar.setTitle((CharSequence) obj);
                return jue.a;
            case 7:
                StickerPreviewScreen stickerPreviewScreen2 = (StickerPreviewScreen) this.a;
                k77[] k77VarArr6 = StickerPreviewScreen.E0;
                stickerPreviewScreen2.getClass();
                if (((sg9) obj) instanceof v03) {
                    k77 k77Var2 = StickerPreviewScreen.E0[1];
                    String strI = us8.i(((Number) stickerPreviewScreen2.a.a(stickerPreviewScreen2)).longValue(), "chats?id=");
                    Iterator it = stickerPreviewScreen2.getRouter().e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str4 = ((vgc) next).b;
                            if (str4 == null || !h0e.R(str4, strI, false)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    vgc vgcVar = (vgc) next;
                     = vgcVar != null ? vgcVar.b : 0;
                    vgc vgcVar2 = (vgc) o23.Y(p23.A(stickerPreviewScreen2.getRouter().e()) - 1, stickerPreviewScreen2.getRouter().e());
                    if ( == 0 || length() == 0 || !(vgcVar2 == null || (str = vgcVar2.b) == null || !h0e.R(str, strI, false))) {
                        stickerPreviewScreen2.getRouter().C();
                    } else {
                        stickerPreviewScreen2.getRouter().D();
                    }
                }
                return jue.a;
            case 8:
                h05 h05Var = (h05) obj;
                StickerPreviewScreen stickerPreviewScreen3 = (StickerPreviewScreen) this.a;
                k77[] k77VarArr7 = StickerPreviewScreen.E0;
                stickerPreviewScreen3.getClass();
                if (h05Var instanceof led) {
                    hba hbaVar = new hba(stickerPreviewScreen3);
                    led ledVar = (led) h05Var;
                    hbaVar.f(new vba(ledVar.a));
                    hbaVar.i(stickerPreviewScreen3.getContext().getString(ledVar.b));
                    hbaVar.j();
                }
                return jue.a;
            case 9:
                hud hudVar = (hud) obj;
                StickerSetBottomSheet stickerSetBottomSheet = (StickerSetBottomSheet) this.a;
                k77[] k77VarArr8 = StickerSetBottomSheet.E0;
                if (hudVar == null) {
                    stickerSetBottomSheet.getClass();
                } else {
                    stickerSetBottomSheet.getClass();
                    k77[] k77VarArr9 = StickerSetBottomSheet.E0;
                    k77 k77Var3 = k77VarArr9[3];
                    ((View) stickerSetBottomSheet.D0.getValue()).setVisibility(8);
                    List list = hudVar.X;
                    int size = list.size();
                    String str5 = String.format(stickerSetBottomSheet.getContext().getResources().getQuantityString(haa.a, size), Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                    int i2 = hudVar.Y;
                    int i3 = i2 == 2 ? iaa.b : iaa.a;
                    u0a u0aVar = i2 == 2 ? u0a.b : u0a.a;
                    gwd gwdVar = (gwd) stickerSetBottomSheet.z0.T0(stickerSetBottomSheet, k77VarArr9[1]);
                    ?? A = hudVar.b.a(stickerSetBottomSheet.getContext());
                    gwdVar.a.setText(A != 0 ? A : "");
                    gwdVar.b.setText(str5);
                    OneMeButton oneMeButton = gwdVar.c;
                    oneMeButton.setText(i3);
                    oneMeButton.setMode(u0aVar);
                    oneMeButton.setVisibility(0);
                    stickerSetBottomSheet.B0.E(list);
                }
                return jue.a;
            case 10:
                xrc xrcVar = (xrc) obj;
                StickersSearchScreen stickersSearchScreen = (StickersSearchScreen) this.a;
                k77[] k77VarArr10 = StickersSearchScreen.y0;
                stickersSearchScreen.getClass();
                int iT = hr1.t(xrcVar.a);
                cpf cpfVar = stickersSearchScreen.x0;
                nl0 nl0Var = stickersSearchScreen.Z;
                nl0 nl0Var2 = stickersSearchScreen.w0;
                if (iT == 0) {
                    View view = stickersSearchScreen.getView();
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        jjd.f(viewGroup, (View) nl0Var.getValue(), -1);
                    }
                    ((View) nl0Var.getValue()).setVisibility(0);
                    at7.z(nl0Var2);
                    stickersSearchScreen.l0().setVisibility(8);
                    cpfVar.E(hw4.a);
                    stickersSearchScreen.l0().setRefreshingNext(false);
                } else if (iT == 1) {
                    cpfVar.E(xrcVar.b);
                    at7.z(nl0Var);
                    at7.z(nl0Var2);
                    stickersSearchScreen.l0().setVisibility(0);
                    stickersSearchScreen.l0().setRefreshingNext(stickersSearchScreen.m0().r());
                } else {
                    if (iT != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    View view2 = stickersSearchScreen.getView();
                    ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                    if (viewGroup2 != null) {
                        View view3 = (View) nl0Var2.getValue();
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.topMargin = ((raa) stickersSearchScreen.Y.T0(stickersSearchScreen, StickersSearchScreen.y0[2])).getMeasuredHeight();
                        jjd.e(viewGroup2, view3, layoutParams);
                    }
                    ((View) nl0Var2.getValue()).setVisibility(0);
                    at7.z(nl0Var);
                    stickersSearchScreen.l0().setVisibility(8);
                }
                return jue.a;
            case 11:
                StickersSearchScreen stickersSearchScreen2 = (StickersSearchScreen) this.a;
                k77[] k77VarArr11 = StickersSearchScreen.y0;
                stickersSearchScreen2.getClass();
                if (((sg9) obj) instanceof v03) {
                    bm3.p(stickersSearchScreen2);
                    stickersSearchScreen2.getRouter().C();
                }
                return jue.a;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                String str6 = (String) obj;
                cwd cwdVar = (cwd) this.a;
                String name = cwd.class.getName();
                fn6 fn6Var = udd.e;
                if (fn6Var != null) {
                    cwdVar.getClass();
                    if (fn6Var.c()) {
                        fn6Var.d(tn7.X, name, rf0.h("Stickers search. start, q:", str6), null);
                    }
                }
                cwdVar.B0.o1(cwdVar, cwd.D0[0], xs7.D(cwdVar.a, ((n3a) cwdVar.c).b(), ru3.b, new bwd(str6, cwdVar, null)));
                return jue.a;
            case 13:
                String str7 = (String) obj;
                qwd qwdVar = (qwd) this.a;
                String name2 = qwd.class.getName();
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null) {
                    qwdVar.getClass();
                    if (fn6Var2.c()) {
                        fn6Var2.d(tn7.X, name2, rf0.h("Stickers sets search. start, q:", str7), null);
                    }
                }
                qwdVar.i.o1(qwdVar, qwd.j[0], xs7.E(qwdVar.c, null, ru3.b, new pwd(str7, qwdVar, null), 1));
                return jue.a;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                cxd cxdVar = (cxd) obj;
                gxd gxdVar = (gxd) this.a;
                gxdVar.getClass();
                if (cxdVar.a != null && cxdVar.b != null && cxdVar.c != null) {
                    lg7 lg7VarC = hwf.c();
                    List list2 = cxdVar.a;
                    lge lgeVar = (list2 == null || list2.isEmpty()) ? null : new lge(gxdVar.q(list2));
                    hge hgeVar = new hge(sca.p);
                    Integer numValueOf = Integer.valueOf(qca.c);
                    w6d w6dVar = w6d.a;
                    o7d o7dVar = new o7d(9223372036854775806L, 0, hgeVar, null, lgeVar, numValueOf, w6dVar, null, null, 0, null, 1928);
                    vwd.c.getClass();
                    lg7VarC.add(new ctc(o7dVar, new a34(":stickers/recent"), rca.m, 9223372036854775806L, 1));
                    List list3 = cxdVar.b;
                    lg7VarC.add(new ctc(new o7d(9223372036854775805L, 0, new hge(sca.d), null, (list3 == null || list3.isEmpty()) ? null : new lge(gxdVar.q(list3)), Integer.valueOf(phc.K), w6dVar, null, null, 0, null, 1928), new a34(":stickers/favorite"), rca.h, 9223372036854775805L, 3));
                    List list4 = cxdVar.c;
                    if (list4 != null && !list4.isEmpty()) {
                        lg7VarC.add(new ysc(rca.s, new hge(sca.r)));
                        List<xtd> list5 = cxdVar.c;
                        if (list5 != null && !list5.isEmpty()) {
                            for (xtd xtdVar : list5) {
                                long j = xtdVar.a;
                                String str8 = xtdVar.b;
                                lg7VarC.add(new btc(j, xtdVar.c, str8 == null ? "" : str8, gxdVar.q(xtdVar.h), xtdVar.g, list5.size() > 1));
                            }
                        }
                    }
                    lg7 lg7VarA = hwf.a(lg7VarC);
                    gxdVar.X.setValue(lg7VarA);
                    String name3 = gxd.class.getName();
                    fn6 fn6Var3 = udd.e;
                    if (fn6Var3 != null && fn6Var3.c()) {
                        fn6Var3.d(tn7.X, name3, wn6.h(lg7VarA.getSize(), "process sections. finish, size:"), null);
                    }
                }
                return jue.a;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                sed sedVar = (sed) obj;
                StickersShowcaseScreen stickersShowcaseScreen = (StickersShowcaseScreen) this.a;
                k77[] k77VarArr12 = StickersShowcaseScreen.z0;
                stickersShowcaseScreen.getClass();
                int iOrdinal = sedVar.a.ordinal();
                z51 z51Var = stickersShowcaseScreen.y0;
                nl0 nl0Var3 = stickersShowcaseScreen.Z;
                nl0 nl0Var4 = stickersShowcaseScreen.w0;
                if (iOrdinal == 0) {
                    View view4 = stickersShowcaseScreen.getView();
                    ViewGroup viewGroup3 = view4 instanceof ViewGroup ? (ViewGroup) view4 : null;
                    if (viewGroup3 != null) {
                        jjd.f(viewGroup3, (View) nl0Var3.getValue(), -1);
                    }
                    ((View) nl0Var3.getValue()).setVisibility(0);
                    at7.z(nl0Var4);
                    stickersShowcaseScreen.l0().setVisibility(8);
                    z51Var.E(hw4.a);
                    stickersShowcaseScreen.l0().setRefreshingNext(false);
                } else if (iOrdinal == 1 || iOrdinal == 2) {
                    z51Var.E(sedVar.b);
                    at7.z(nl0Var3);
                    at7.z(nl0Var4);
                    stickersShowcaseScreen.l0().setVisibility(0);
                    stickersShowcaseScreen.l0().setRefreshingNext(stickersShowcaseScreen.m0().r());
                } else {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    View view5 = stickersShowcaseScreen.getView();
                    ViewGroup viewGroup4 = view5 instanceof ViewGroup ? (ViewGroup) view5 : null;
                    if (viewGroup4 != null) {
                        View view6 = (View) nl0Var4.getValue();
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams2.topMargin = ((nea) stickersShowcaseScreen.X.T0(stickersShowcaseScreen, StickersShowcaseScreen.z0[1])).getMeasuredHeight();
                        jjd.e(viewGroup4, view6, layoutParams2);
                    }
                    nl0Var4.getValue();
                    ((View) nl0Var4.getValue()).setVisibility(0);
                    at7.z(nl0Var3);
                    stickersShowcaseScreen.l0().setVisibility(8);
                }
                return jue.a;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                qed qedVar = (qed) obj;
                StickersShowcaseScreen stickersShowcaseScreen2 = (StickersShowcaseScreen) this.a;
                k77[] k77VarArr13 = StickersShowcaseScreen.z0;
                stickersShowcaseScreen2.getClass();
                if (qedVar instanceof qed) {
                    gba gbaVar = stickersShowcaseScreen2.x0;
                    if (gbaVar != null) {
                        gbaVar.a();
                    }
                    hba hbaVar2 = new hba(stickersShowcaseScreen2);
                    hbaVar2.f(new vba(qedVar.a));
                    hbaVar2.i(stickersShowcaseScreen2.getContext().getString(qedVar.b));
                    stickersShowcaseScreen2.x0 = hbaVar2.j();
                }
                return jue.a;
            case LangUtils.HASH_SEED /* 17 */:
                StickersShowcaseScreen stickersShowcaseScreen3 = (StickersShowcaseScreen) this.a;
                k77[] k77VarArr14 = StickersShowcaseScreen.z0;
                stickersShowcaseScreen3.getClass();
                if (((sg9) obj) instanceof v03) {
                    stickersShowcaseScreen3.getRouter().C();
                }
                return jue.a;
            case 18:
                kyd kydVar = (kyd) this.a;
                kydVar.getClass();
                lg7 lg7VarC2 = hwf.c();
                for (osd osdVar : (List) obj) {
                    String str9 = osdVar.w0;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (str9.length() == 0) {
                        str9 = osdVar.o;
                    }
                    String str10 = str9;
                    String str11 = ((kb5) ((jb5) kydVar.x0.getValue())).v() ? osdVar.D0 : null;
                    long j2 = osdVar.a;
                    long j3 = osdVar.z0;
                    lg7VarC2.add(new ktd(j2, j3, j3, str10, osdVar.A0, str11, osdVar.b, osdVar.c, false, false, 0L, 7744));
                }
                kydVar.B0.setValue(hwf.a(lg7VarC2));
                return jue.a;
            case 19:
                wve wveVar = (wve) obj;
                h6e h6eVar = (h6e) this.a;
                h6eVar.getClass();
                w09 w09Var = new w09(new djc(new y5e(h6eVar, wveVar, null)), wveVar, 12);
                int i4 = zp4.o;
                return new ck5(new bc(new bc(vx3.M(w09Var, mt0.P(500, eq4.MILLISECONDS)), 17, new zl5(h6eVar, wveVar, , 10)), 18, new z5e(h6eVar, null)), new a6e(h6eVar, null), 5);
            case 20:
                h6e h6eVar2 = (h6e) this.a;
                h6eVar2.getClass();
                return new q02(new w5e(h6eVar2, (fwe) obj, null), bw4.a, -2, 1, 0);
            case 21:
                tf3 tf3Var = (tf3) obj;
                oue oueVar = (oue) this.a;
                oueVar.getClass();
                boolean zC = tf3Var.c();
                grd grdVar = oueVar.h;
                if (zC || tf3Var.s()) {
                    grdVar.setValue(null);
                } else {
                    grdVar.m(null, new lue(tf3Var.n()));
                }
                return jue.a;
            default:
                ((UploadFileAttachWorker) this.a).g((bt8) obj);
                return jue.a;
        }
    }
}
