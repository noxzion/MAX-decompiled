package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.profile.ProfileScreen;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.upload.workers.UploadDraftMediaWorker;

/* loaded from: classes2.dex */
public final class wwc implements ta9, nbc, v51, pm1, of3, iba, jyc, Provider, i8, i36, u1e, k7d, dj7, htd, k1e, tm0 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ wwc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.k7d
    public void A(long j, boolean z) {
        ((i26) this.b).invoke(Long.valueOf(j), Boolean.valueOf(z));
    }

    @Override // defpackage.tm0
    public void B() {
        ((gqe) this.b).getClass();
    }

    @Override // defpackage.dj7
    public void E(gj7 gj7Var, long j, long j2) {
        boolean z;
        gvf gvfVar = (gvf) this.b;
        if (gvfVar != null) {
            synchronized (vx3.d) {
                z = vx3.e;
            }
            if (z) {
                gvfVar.o();
            } else {
                ((uy3) gvfVar.b).x(new IOException(new ConcurrentModificationException()));
            }
        }
    }

    @Override // defpackage.jyc
    public boolean F(long j) {
        boolean zF;
        boolean z = false;
        do {
            long jF = f();
            if (jF == Long.MIN_VALUE) {
                break;
            }
            zF = false;
            for (jyc jycVar : (jyc[]) this.b) {
                long jF2 = jycVar.f();
                boolean z2 = jF2 != Long.MIN_VALUE && jF2 <= j;
                if (jF2 == jF || z2) {
                    zF |= jycVar.F(j);
                }
            }
            z |= zF;
        } while (zF);
        return z;
    }

    @Override // defpackage.pm1
    public void G(le1 le1Var) {
        gk1 gk1Var = ((ik1) this.b).c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            aj1 aj1VarZ0 = ((yg1) gk1Var).a.z0();
            u81 u81VarS = aj1VarZ0.s();
            Map map = (Map) aj1VarZ0.H0.getValue();
            boolean z = u81VarS.g;
            le1 le1Var2 = ((lm1) aj1VarZ0.A0.a.getValue()).b;
            Object obj = null;
            if (z) {
                le1Var2 = null;
            } else if (u81VarS.m) {
                Iterator it = map.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!hhd.f((le1) next, le1Var2)) {
                        obj = next;
                        break;
                    }
                }
                le1Var2 = (le1) obj;
            }
            aj1VarZ0.c.i(le1Var2);
        }
    }

    @Override // defpackage.ta9
    public void H() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.ta9
    public void I() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        ((aed) ((oq2) this.b)).b.invoke(jbaVar);
    }

    @Override // defpackage.ta9
    public void K() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.ta9
    public void N() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.tm0
    public void O(String str, Bitmap bitmap) {
        gqe gqeVar = (gqe) this.b;
        gqeVar.getClass();
        gqeVar.E0 = str;
        gqeVar.B0 = true;
        gqeVar.setImageBitmap(bitmap);
    }

    @Override // defpackage.pm1
    public void P() {
        gk1 gk1Var = ((ik1) this.b).c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            ((yg1) gk1Var).a.z0().Z.c();
        }
    }

    @Override // defpackage.u1e
    public void Q(byte[] bArr, int i, int i2, t1e t1eVar, nf3 nf3Var) {
        uw3 uw3VarA;
        ija ijaVar = (ija) this.b;
        ijaVar.E(i2 + i, bArr);
        ijaVar.G(i);
        ArrayList arrayList = new ArrayList();
        while (ijaVar.a() > 0) {
            oyb.c("Incomplete Mp4Webvtt Top Level box header found.", ijaVar.a() >= 8);
            int iG = ijaVar.g();
            if (ijaVar.g() == 1987343459) {
                int i3 = iG - 8;
                CharSequence charSequenceF = null;
                sw3 sw3VarB = null;
                while (i3 > 0) {
                    oyb.c("Incomplete vtt cue box header found.", i3 >= 8);
                    int iG2 = ijaVar.g();
                    int iG3 = ijaVar.g();
                    int i4 = iG2 - 8;
                    byte[] bArr2 = ijaVar.a;
                    int i5 = ijaVar.b;
                    int i6 = oze.a;
                    String str = new String(bArr2, i5, i4, f22.c);
                    ijaVar.H(i4);
                    i3 = (i3 - 8) - i4;
                    if (iG3 == 1937011815) {
                        qqf qqfVar = new qqf();
                        sqf.e(str, qqfVar);
                        sw3VarB = qqfVar.b();
                    } else if (iG3 == 1885436268) {
                        charSequenceF = sqf.f(null, str.trim(), Collections.emptyList());
                    }
                }
                if (charSequenceF == null) {
                    charSequenceF = "";
                }
                if (sw3VarB != null) {
                    sw3VarB.a = charSequenceF;
                    uw3VarA = sw3VarB.a();
                } else {
                    Pattern pattern = sqf.a;
                    qqf qqfVar2 = new qqf();
                    qqfVar2.c = charSequenceF;
                    uw3VarA = qqfVar2.b().a();
                }
                arrayList.add(uw3VarA);
            } else {
                ijaVar.H(iG - 8);
            }
        }
        nf3Var.accept(new xw3(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.u1e
    public int R() {
        return 2;
    }

    @Override // defpackage.pm1
    public void S(le1 le1Var) {
        gk1 gk1Var = ((ik1) this.b).c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            ((yg1) gk1Var).a.z0().v(le1Var);
        }
    }

    @Override // defpackage.dj7
    public sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        gvf gvfVar = (gvf) this.b;
        if (gvfVar != null) {
            ((uy3) gvfVar.b).x(iOException);
        }
        return ul7.X;
    }

    public Object V(Object obj) {
        return ((Thread) obj).getState();
    }

    public boolean W(CharSequence charSequence, bpa bpaVar) {
        String str = bpaVar.b;
        if (str.length() == 0) {
            return false;
        }
        Matcher matcher = ((lhd) this.b).s(str).matcher(charSequence);
        if (matcher.lookingAt()) {
            return matcher.matches();
        }
        return false;
    }

    public void X(Exception exc) {
        oyb.b("Audio sink error", exc);
        otf otfVar = ((l28) this.b).V1;
        Handler handler = (Handler) otfVar.a;
        if (handler != null) {
            handler.post(new w50(otfVar, exc, 1));
        }
    }

    public void Y(Object obj, boolean z) {
        ov0 ov0Var = (ov0) obj;
        j8e j8eVar = (j8e) this.b;
        synchronized (j8eVar) {
            try {
                if (z) {
                    ((LinkedHashSet) j8eVar.o).add(ov0Var);
                } else {
                    ((LinkedHashSet) j8eVar.o).remove(ov0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Z(String str, sf7 sf7Var) {
        ProfileScreen profileScreen = (ProfileScreen) ((seb) this.b).X;
        profileScreen.q0().x(1, str, sf7Var);
        int iOrdinal = sf7Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 4) {
                fgb fgbVarQ0 = profileScreen.q0();
                String strA = ((gg7) fgbVarQ0.C0.getValue()).a(str);
                if (strA == null) {
                    return;
                }
                fgbVarQ0.v(strA);
                return;
            }
            if (iOrdinal != 6) {
                return;
            }
        }
        profileScreen.q0().v(str);
    }

    @Override // defpackage.i36, defpackage.zhd
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    public void a0(String str, sf7 sf7Var, MotionEvent motionEvent) {
        List listB;
        ProfileScreen profileScreen = (ProfileScreen) ((seb) this.b).X;
        ocb ocbVar = (ocb) profileScreen.q0().M0.getValue();
        ocbVar.getClass();
        int iOrdinal = sf7Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 4 || iOrdinal == 6) {
            int iT = hr1.t(bm3.u(str) ? 3 : bm3.v(str) ? 2 : 1);
            j8e j8eVar = ocbVar.a;
            if (iT != 0) {
                if (iT == 1) {
                    mn mnVar = (mn) j8eVar.c;
                    listB = p23.B((pq3) mnVar.b, (pq3) mnVar.c);
                } else {
                    if (iT != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f2b f2bVar = (f2b) j8eVar.b;
                    listB = p23.B((pq3) f2bVar.b, (pq3) f2bVar.c);
                }
            } else if (sf7Var == sf7.X) {
                v2b v2bVar = (v2b) ((e3) j8eVar.o).a;
                listB = p23.B((pq3) v2bVar.b, (pq3) v2bVar.c);
            } else {
                otf otfVar = (otf) j8eVar.a;
                listB = p23.B((pq3) otfVar.a, (pq3) otfVar.b);
            }
        } else {
            listB = null;
        }
        if (listB == null || listB.isEmpty()) {
            return;
        }
        profileScreen.q0().x(2, str, sf7Var);
        pfa.a(1).k().f(motionEvent.getRawX(), motionEvent.getRawY()).h(jjd.j(new wia("profile:contextmenu:link", str), new wia("profile:contextmenu:link_type", Integer.valueOf(sf7Var.ordinal())))).i(new lge(str)).e(listB).build().q(profileScreen);
        View view = profileScreen.getView();
        if (view != null) {
            lp.K(view, je6.LONG_PRESS);
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws Throwable {
        switch (this.a) {
            case 7:
                wve wveVar = (wve) obj;
                wy1 wy1Var = (wy1) this.b;
                wy1Var.getClass();
                if (wveVar.a()) {
                    String str = wveVar.h.a;
                    d0d d0dVar = wy1Var.a;
                    if (d0dVar == null) {
                        d0dVar = null;
                    }
                    aw2 aw2Var = (aw2) ((bv2) d0dVar.J.getValue());
                    long j = wy1Var.o;
                    i22 i22Var = (i22) aw2Var.m(j).a.getValue();
                    if (i22Var != null) {
                        pn2 pn2Var = new pn2(i22Var.b.a, 0, null, false, null, null, null, str, wy1Var.X, null, false, 0L);
                        n83 n83Var = wy1Var.w0;
                        if (n83Var != null) {
                            yhd yhdVarL = ((gy9) wy1Var.a()).L(pn2Var, ((nbe) wy1Var.q()).a());
                            d0d d0dVar2 = wy1Var.a;
                            if (d0dVar2 == null) {
                                d0dVar2 = null;
                            }
                            lce lceVar = (lce) d0dVar2.I.getValue();
                            lceVar.getClass();
                            ho5 ho5VarJ = yhdVarL.j(new ice(lceVar, 3, 0));
                            pn1 pn1Var = new pn1(new mod(8, wy1Var), 2, new gvf(7, wy1Var));
                            ho5VarJ.k(pn1Var);
                            n83Var.a(pn1Var);
                            break;
                        }
                    } else {
                        udd.s(wy1Var.Z, us8.i(j, "updateChatAvatar: chat not found, chatId="), null);
                        wy1Var.y();
                        break;
                    }
                }
                break;
            default:
                List<fm4> list = (List) obj;
                gm4 gm4Var = (gm4) this.b;
                gm4Var.getClass();
                udd.q(gm4.g, wn6.h(list.size(), "startUploads: count = "));
                for (fm4 fm4Var : list) {
                    k77 k77Var = gm4.f[1];
                    uc5 uc5Var = (uc5) gm4Var.c.get();
                    uc5Var.getClass();
                    StringBuilder sb = new StringBuilder("UploadDraftMediaWorker/");
                    yl4 yl4Var = fm4Var.a;
                    sb.append(yl4Var.a);
                    sb.append(":");
                    String str2 = yl4Var.b;
                    sb.append(str2);
                    String string = sb.toString();
                    bfa bfaVar = (bfa) ((bfa) ((bfa) new bfa(UploadDraftMediaWorker.class).setConstraints(new if3(2, false, false, false, false, -1L, -1L, o23.w0(new LinkedHashSet())))).setExpedited(vga.a)).setBackoffCriteria(he0.a, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS);
                    HashMap map = new HashMap();
                    map.put("workName", string);
                    map.put(ApiProtocol.PARAM_CHAT_ID, Long.valueOf(yl4Var.a));
                    map.put("attachLocalId", str2);
                    map.put("draft.path", fm4Var.b);
                    map.put("draft.lastModified", Long.valueOf(fm4Var.c));
                    map.put("draft.uploadType", sxe.q(fm4Var.d));
                    f3f f3fVar = fm4Var.e;
                    if (f3fVar != null) {
                        map.put("draft.videoConvertOptions", true);
                        map.put("draft.videoConvertOptions.quality", f3fVar.a.name());
                        map.put("draft.videoConvertOptions.startTrimPosition", Float.valueOf(f3fVar.b));
                        map.put("draft.videoConvertOptions.endTrimPosition", Float.valueOf(f3fVar.c));
                        map.put("draft.videoConvertOptions.mute", Boolean.valueOf(f3fVar.d));
                    }
                    zy3 zy3Var = new zy3(map);
                    zy3.f(zy3Var);
                    uc5Var.a.b(string, a35.b, (cfa) ((bfa) bfaVar.setInputData(zy3Var)).build(), false).m();
                }
                break;
        }
    }

    @Override // defpackage.jyc
    public boolean b() {
        for (jyc jycVar : (jyc[]) this.b) {
            if (jycVar.b()) {
                return true;
            }
        }
        return false;
    }

    public Iterator b0() {
        return ((Iterable) this.b).iterator();
    }

    public Long c0(Long l) {
        if (l.longValue() < 0) {
            this.b = null;
            return null;
        }
        Long l2 = (Long) this.b;
        this.b = l;
        if (l2 != null && l.longValue() >= l2.longValue()) {
            return Long.valueOf(l.longValue() - l2.longValue());
        }
        return null;
    }

    @Override // defpackage.i36
    public void e(Throwable th) throws Exception {
        ((lr6) this.b).close();
    }

    @Override // defpackage.jyc
    public long f() {
        long jMin = Long.MAX_VALUE;
        for (jyc jycVar : (jyc[]) this.b) {
            long jF = jycVar.f();
            if (jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        try {
            ((mm0) this.b).a(bitmap);
        } finally {
            bitmap.recycle();
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return ((s16) this.b).invoke();
    }

    @Override // defpackage.htd
    public void m(ktd ktdVar) {
    }

    @Override // defpackage.ta9
    public void n() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.ta9
    public void q() {
        e40.a((e40) this.b);
    }

    @Override // defpackage.jyc
    public long r() {
        long jMin = Long.MAX_VALUE;
        for (jyc jycVar : (jyc[]) this.b) {
            long jR = jycVar.r();
            if (jR != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jR);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.htd
    public void t(ktd ktdVar) {
        k77[] k77VarArr = StickerSetBottomSheet.E0;
        ((ttd) ((StickerSetBottomSheet) this.b).w0.getValue()).s(ktdVar.a);
    }

    @Override // defpackage.jyc
    public void u(long j) {
        for (jyc jycVar : (jyc[]) this.b) {
            jycVar.u(j);
        }
    }

    @Override // defpackage.pm1
    public void v(le1 le1Var, Point point) {
        le1 le1Var2;
        gk1 gk1Var;
        ik1 ik1Var = (ik1) this.b;
        bga bgaVar = ik1Var.a1;
        if (bgaVar == null || (le1Var2 = bgaVar.c) == null || (gk1Var = ik1Var.c1) == null) {
            return;
        }
        smc smcVar = CallScreen.T0;
        ((yg1) gk1Var).a.z0().x(le1Var2, null);
    }

    @Override // defpackage.i8
    public void w(Object obj) {
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        c cVar = (c) this.b;
        qx5 qx5Var = (qx5) cVar.F.pollFirst();
        if (qx5Var == null) {
            return;
        }
        a aVarC = cVar.c.c(qx5Var.a);
        if (aVarC == null) {
            return;
        }
        aVarC.K0(qx5Var.b, strArr, iArr);
    }

    @Override // defpackage.dj7
    public void x(gj7 gj7Var, long j, long j2, boolean z) {
    }

    @Override // defpackage.pm1
    public void y(le1 le1Var) {
        gk1 gk1Var = ((ik1) this.b).c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            yl1 yl1Var = ((yg1) gk1Var).a.z0().Z;
            yl1Var.getClass();
            if (le1Var.equals(le1.c)) {
                return;
            }
            po1 po1Var = yl1Var.b;
            if (((zw3) po1Var.b().getValue()).h) {
                po1Var.h(le1Var, false);
            }
        }
    }

    @Override // defpackage.ta9
    public void z() {
        e40.a((e40) this.b);
    }

    public wwc(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = 0;
        this.b = oneMeRoomDatabase;
        new sh(oneMeRoomDatabase, 21);
    }

    public wwc(xe6 xe6Var) {
        this.a = 29;
        this.b = (TorchFlashRequiredFor3aUpdateQuirk) xe6Var.j(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public wwc(CameraDevice cameraDevice) {
        this.a = 6;
        cameraDevice.getClass();
        this.b = new tt1(cameraDevice, null);
    }

    public wwc(int i) {
        this.a = i;
        switch (i) {
            case 18:
                this.b = new ija();
                break;
            case 21:
                this.b = new lhd(100);
                break;
            case 26:
                this.b = new smc(9);
                break;
        }
    }

    public wwc(w4 w4Var) {
        this.a = 19;
        this.b = new r7e(new jq2(w4Var, 11));
    }
}
