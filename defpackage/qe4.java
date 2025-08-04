package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.hardware.fingerprint.FingerprintManager;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.apache.http.HttpStatus;
import org.apache.http.util.LangUtils;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class qe4 implements k7d, i36, pg6, bj6, nm6, el8, nbc, nr6 {
    public static final qe4 o = new qe4(1);
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ qe4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.k7d
    public void A(long j, boolean z) {
        ((i26) this.b).invoke(Long.valueOf(j), Boolean.valueOf(z));
    }

    public void B(String str) {
        v2b v2bVar;
        boolean z;
        if (str == null || h0e.c0(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("commands");
            if (jSONObjectOptJSONObject == null || (v2bVar = (v2b) this.c) == null) {
                return;
            }
            long jOptLong = jSONObjectOptJSONObject.optLong("globalShutdownMs");
            Long lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("featureShutdownMs"));
            String str2 = (String) this.b;
            if (str2 == null) {
                lValueOf = null;
            }
            jSONObjectOptJSONObject.optLong("tagShutdownMs");
            SharedPreferences.Editor editorEdit = v2bVar.l().edit();
            boolean z2 = true;
            if (jOptLong > 0) {
                editorEdit.putLong("system.shutdown.until.ts", System.currentTimeMillis() + jOptLong);
                z = true;
            } else {
                z = false;
            }
            if (str2 == null || lValueOf == null || lValueOf.longValue() <= 0) {
                z2 = z;
            } else {
                editorEdit.putLong(wn6.i("system.", str2, ".shutdown.until.ts"), lValueOf.longValue() + System.currentTimeMillis());
            }
            if (z2) {
                editorEdit.apply();
            }
        } catch (Exception unused) {
        }
    }

    public boolean C(String str) {
        pec pecVarA = pec.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.b;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            boolean z = false;
            if (cursorO.moveToFirst()) {
                z = cursorO.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public void D(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        ws6 ws6VarJ = ws6.j(hashSet);
        hashSet.clear();
        po5 po5VarListIterator = ws6VarJ.listIterator(0);
        while (po5VarListIterator.hasNext()) {
            u64 u64Var = (u64) po5VarListIterator.next();
            u64Var.getClass();
            u64Var.j(exc, z ? 1 : 3);
        }
    }

    public void E(int i, Bundle bundle, Messenger messenger) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.arg1 = 1;
        if (bundle != null) {
            messageObtain.setData(bundle);
        }
        messageObtain.replyTo = messenger;
        ((Messenger) this.b).send(messageObtain);
    }

    public void F(final gt0 gt0Var) {
        if (this == o) {
            gt0Var.E();
            gt0Var.D();
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.b;
        if (viewPropertyAnimator != null) {
            final int i = 0;
            viewPropertyAnimator.withStartAction(new Runnable() { // from class: kg
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            gt0Var.E();
                            break;
                        default:
                            gt0Var.D();
                            break;
                    }
                }
            });
            final int i2 = 1;
            viewPropertyAnimator.withEndAction(new Runnable() { // from class: kg
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            gt0Var.E();
                            break;
                        default:
                            gt0Var.D();
                            break;
                    }
                }
            });
            return;
        }
        Animation animation = (Animation) this.c;
        if (animation != null) {
            animation.setAnimationListener(new ng(4, gt0Var));
        }
    }

    public void G(tt7 tt7Var) {
        try {
            x3g x3gVar = (x3g) this.b;
            Parcel parcelG0 = x3gVar.G0();
            u1g.b(parcelG0, tt7Var);
            Parcel parcelR = x3gVar.R(parcelG0, 91);
            parcelR.readInt();
            parcelR.recycle();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void H(hy5 hy5Var) {
        x3g x3gVar = (x3g) this.b;
        try {
            if (hy5Var == null) {
                Parcel parcelG0 = x3gVar.G0();
                u1g.c(parcelG0, null);
                x3gVar.H0(parcelG0, 28);
            } else {
                r0g r0gVar = new r0g(hy5Var, (byte) 0);
                Parcel parcelG02 = x3gVar.G0();
                u1g.c(parcelG02, r0gVar);
                x3gVar.H0(parcelG02, 28);
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void I(hy5 hy5Var) {
        x3g x3gVar = (x3g) this.b;
        try {
            if (hy5Var == null) {
                Parcel parcelG0 = x3gVar.G0();
                u1g.c(parcelG0, null);
                x3gVar.H0(parcelG0, 30);
            } else {
                r0g r0gVar = new r0g(hy5Var);
                Parcel parcelG02 = x3gVar.G0();
                u1g.c(parcelG02, r0gVar);
                x3gVar.H0(parcelG02, 30);
            }
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public void J(ConversationEndReason conversationEndReason) {
        if (conversationEndReason == null) {
            return;
        }
        ConversationEndReason conversationEndReason2 = (ConversationEndReason) this.c;
        xwb xwbVar = (xwb) this.b;
        if (conversationEndReason2 == null) {
            this.c = conversationEndReason;
            xwbVar.log("CallEndInfoHolder", "set end reason " + conversationEndReason);
            return;
        }
        xwbVar.log("CallEndInfoHolder", "warning: trying to replace end reason from " + conversationEndReason2 + " to " + conversationEndReason);
    }

    public void K(int i) {
        grd grdVar = (grd) this.b;
        kt8 kt8Var = (kt8) grdVar.getValue();
        if (i == 4) {
            if ((kt8Var != null ? kt8Var.a : 0) != 2) {
                return;
            }
        }
        if (i == 0) {
            i = (kt8Var != null ? kt8Var.a : 0) == 2 ? 3 : 2;
        }
        grdVar.m(null, new kt8(i));
    }

    @Override // defpackage.k7d
    public void T(long j) {
        ((u16) this.c).invoke(Long.valueOf(j));
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 9:
                lr1 lr1Var = (lr1) this.c;
                if (lr1Var.E0.b == 2 && lr1Var.W0 == 9) {
                    ((lr1) this.c).F(10);
                    break;
                }
                break;
            default:
                ((Surface) this.b).release();
                ((SurfaceTexture) this.c).release();
                break;
        }
    }

    @Override // defpackage.bj6
    public lja b() {
        return new mn(((bj6) this.b).b(), (List) this.c, false, 16);
    }

    @Override // defpackage.nr6
    public lr6 c() {
        return u(((nr6) this.b).c());
    }

    @Override // defpackage.nr6
    public void close() {
        ((nr6) this.b).close();
    }

    @Override // defpackage.el8
    public e13 d(Object obj, e13 e13Var) {
        ((gl8) this.c).u(obj);
        return ((el8) this.b).d(obj, e13Var);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        c2d c2dVar;
        switch (this.a) {
            case 9:
                if (!(th instanceof DeferrableSurface$SurfaceClosedException)) {
                    if (th instanceof CancellationException) {
                        ((lr1) this.c).toString();
                        return;
                    }
                    if (((lr1) this.c).W0 == 9) {
                        ((lr1) this.c).E(9, new u80(th, 4), true);
                    }
                    Objects.toString((lr1) this.c);
                    lr1 lr1Var = (lr1) this.c;
                    if (lr1Var.A0 == ((ww1) this.b)) {
                        lr1Var.D();
                        return;
                    }
                    return;
                }
                lr1 lr1Var2 = (lr1) this.c;
                xc4 xc4Var = ((DeferrableSurface$SurfaceClosedException) th).a;
                Iterator it = lr1Var2.a.t().iterator();
                while (true) {
                    if (it.hasNext()) {
                        c2dVar = (c2d) it.next();
                        if (c2dVar.b().contains(xc4Var)) {
                        }
                    } else {
                        c2dVar = null;
                    }
                }
                if (c2dVar != null) {
                    lr1 lr1Var3 = (lr1) this.c;
                    lr1Var3.getClass();
                    vd6 vd6VarA = pa2.A();
                    a2d a2dVar = c2dVar.f;
                    if (a2dVar != null) {
                        new Throwable();
                        lr1Var3.toString();
                        vd6VarA.execute(new dr1(a2dVar, 3, c2dVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }
    }

    @Override // defpackage.nr6
    public int f() {
        return ((nr6) this.b).f();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    @Override // defpackage.nbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r4 = r3.c
            lr7 r4 = (defpackage.lr7) r4
            java.lang.Object r3 = r3.b
            ev3 r3 = (defpackage.ev3) r3
            r4.getClass()
            r3.getClass()
            monitor-enter(r4)
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L56
            int r0 = r3.c     // Catch: java.lang.Throwable -> L5a
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            defpackage.ez3.o(r0)     // Catch: java.lang.Throwable -> L5a
            int r0 = r3.c     // Catch: java.lang.Throwable -> L5a
            int r0 = r0 - r2
            r3.c = r0     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L56
            boolean r0 = r3.d     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L37
            int r0 = r3.c     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L37
            jn r0 = r4.b     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r3.a     // Catch: java.lang.Throwable -> L35
            r0.J(r1, r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            r1 = r2
            goto L38
        L35:
            r3 = move-exception
            goto L58
        L37:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
        L38:
            e13 r0 = r4.h(r3)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            defpackage.e13.S(r0)
            if (r1 == 0) goto L43
            goto L44
        L43:
            r3 = 0
        L44:
            if (r3 == 0) goto L4f
            wwc r0 = r3.e
            if (r0 == 0) goto L4f
            java.lang.Object r3 = r3.a
            r0.Y(r3, r2)
        L4f:
            r4.f()
            r4.c()
            return
        L56:
            r3 = move-exception
            goto L5d
        L58:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r3     // Catch: java.lang.Throwable -> L56
        L5a:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5a
            throw r3     // Catch: java.lang.Throwable -> L56
        L5d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe4.g(java.lang.Object):void");
    }

    @Override // defpackage.el8
    public e13 get(Object obj) {
        e13 e13Var = ((el8) this.b).get(obj);
        gl8 gl8Var = (gl8) this.c;
        if (e13Var == null) {
            gl8Var.m(obj);
        } else {
            gl8Var.k(obj);
        }
        return e13Var;
    }

    @Override // defpackage.nm6
    public long getContentLength() {
        return ((File) this.c).length();
    }

    @Override // defpackage.nm6
    public String getContentType() {
        return (String) this.b;
    }

    @Override // defpackage.nr6
    public int getHeight() {
        return ((nr6) this.b).getHeight();
    }

    @Override // defpackage.el8
    public int getSizeInBytes() {
        return ((el8) this.b).getSizeInBytes();
    }

    @Override // defpackage.nr6
    public Surface getSurface() {
        return ((nr6) this.b).getSurface();
    }

    @Override // defpackage.nr6
    public int getWidth() {
        return ((nr6) this.b).getWidth();
    }

    @Override // defpackage.nr6
    public void h() {
        ((nr6) this.b).h();
    }

    @Override // defpackage.bj6
    public lja i(vi6 vi6Var, ni6 ni6Var) {
        return new mn(((bj6) this.b).i(vi6Var, ni6Var), (List) this.c, false, 16);
    }

    @Override // defpackage.nr6
    public void j(mr6 mr6Var, Executor executor) {
        ((nr6) this.b).j(new w48(this, 13, mr6Var), executor);
    }

    @Override // defpackage.pg6
    public og6 k() {
        return new gq2((r7e) ((t97) this.b), ((w4) this.c).d(tr2.class));
    }

    @Override // defpackage.nr6
    public int l() {
        return ((nr6) this.b).l();
    }

    @Override // defpackage.el8
    public int m(x1b x1bVar) {
        return ((el8) this.b).m(x1bVar);
    }

    @Override // defpackage.nr6
    public lr6 n() {
        return u(((nr6) this.b).n());
    }

    public gj1 o(a30 a30Var) {
        gj1 gj1Var;
        Object objB;
        List listI0;
        HashMap map = (HashMap) this.c;
        gj1 gj1Var2 = (gj1) map.get((v2d) a30Var.b);
        if (gj1Var2 == null && a30Var.a) {
            gj1Var = null;
        } else {
            if (gj1Var2 == null || (objB = gj1Var2.b) == null) {
                objB = "";
            }
            dja djaVar = (dja) a30Var.c;
            if (djaVar.d()) {
                objB = djaVar.b();
            }
            String str = (String) objB;
            Object objValueOf = Boolean.valueOf(gj1Var2 != null ? gj1Var2.c : false);
            dja djaVar2 = (dja) a30Var.o;
            if (djaVar2.d()) {
                objValueOf = djaVar2.b();
            }
            boolean zBooleanValue = ((Boolean) objValueOf).booleanValue();
            List list = gj1Var2 != null ? gj1Var2.d : null;
            List list2 = (List) ((dja) a30Var.X).i();
            Iterable iterable = (List) ((dja) a30Var.Y).i();
            List list3 = (List) ((dja) a30Var.Z).i();
            if (list2 != null) {
                listI0 = list2;
            } else {
                Set setW0 = list3 != null ? o23.w0(list3) : qw4.a;
                if (iterable == null) {
                    iterable = hw4.a;
                }
                listI0 = list != null ? o23.i0(o23.h0(list, setW0), iterable) : o23.h0(iterable, setW0);
            }
            Object objValueOf2 = Integer.valueOf(gj1Var2 != null ? gj1Var2.e : 0);
            dja djaVar3 = (dja) a30Var.w0;
            if (djaVar3.d()) {
                objValueOf2 = djaVar3.b();
            }
            int iIntValue = ((Number) objValueOf2).intValue();
            Object objB2 = gj1Var2 != null ? gj1Var2.f : null;
            dja djaVar4 = (dja) a30Var.x0;
            if (djaVar4.d()) {
                objB2 = djaVar4.b();
            }
            ge1 ge1Var = (ge1) objB2;
            Object objB3 = gj1Var2 != null ? gj1Var2.g : null;
            dja djaVar5 = (dja) a30Var.y0;
            if (djaVar5.d()) {
                objB3 = djaVar5.b();
            }
            v2d v2dVar = (v2d) a30Var.b;
            gj1Var = new gj1(iIntValue, ge1Var, v2dVar, (Long) objB3, str, listI0, zBooleanValue);
            map.put(v2dVar, gj1Var);
        }
        if (gj1Var == null) {
            return null;
        }
        ((ob1) this.b).f.onRoomUpdated(new mj1(gj1Var.a, xie.I(gj1Var)));
        return gj1Var;
    }

    public Size[] p(Size[] sizeArr, int i) {
        List listEmptyList;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(Arrays.asList(sizeArr));
        if (((ExtraSupportedOutputSizeQuirk) this.b) != null) {
            Size[] sizeArr2 = (i == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1440, 1080), new Size(960, 720)} : new Size[0];
            if (sizeArr2.length > 0) {
                arrayList2.addAll(Arrays.asList(sizeArr2));
            }
        }
        o15 o15Var = (o15) this.c;
        o15Var.getClass();
        if (((ExcludedSupportedSizesQuirk) zf4.a.j(ExcludedSupportedSizesQuirk.class)) == null) {
            listEmptyList = new ArrayList();
        } else {
            String str = o15Var.a;
            String str2 = Build.BRAND;
            if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else {
                if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && (i == 34 || i == 35)) {
                        arrayList.add(new Size(720, 720));
                        arrayList.add(new Size(HttpStatus.SC_BAD_REQUEST, HttpStatus.SC_BAD_REQUEST));
                    }
                } else {
                    if ("SAMSUNG".equalsIgnoreCase(str2) && "ON7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                        arrayList = new ArrayList();
                        if (str.equals("0")) {
                            if (i == 34) {
                                arrayList.add(new Size(4128, 3096));
                                arrayList.add(new Size(4128, 2322));
                                arrayList.add(new Size(3088, 3088));
                                arrayList.add(new Size(3264, 2448));
                                arrayList.add(new Size(3264, 1836));
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            } else if (i == 35) {
                                arrayList.add(new Size(4128, 2322));
                                arrayList.add(new Size(3088, 3088));
                                arrayList.add(new Size(3264, 2448));
                                arrayList.add(new Size(3264, 1836));
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else if (str.equals("1") && (i == 34 || i == 35)) {
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2448, 2448));
                            arrayList.add(new Size(1920, 1920));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if ("SAMSUNG".equalsIgnoreCase(str2) && "J7XELTE".equalsIgnoreCase(Build.DEVICE)) {
                        arrayList = new ArrayList();
                        if (str.equals("0")) {
                            if (i == 34) {
                                arrayList.add(new Size(4128, 3096));
                                arrayList.add(new Size(4128, 2322));
                                arrayList.add(new Size(3088, 3088));
                                arrayList.add(new Size(3264, 2448));
                                arrayList.add(new Size(3264, 1836));
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            } else if (i == 35) {
                                arrayList.add(new Size(2048, 1536));
                                arrayList.add(new Size(2048, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else if (str.equals("1") && (i == 34 || i == 35)) {
                            arrayList.add(new Size(2576, 1932));
                            arrayList.add(new Size(2560, 1440));
                            arrayList.add(new Size(1920, 1920));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                        arrayList = new ArrayList();
                        if (str.equals("0") && i == 256) {
                            arrayList.add(new Size(9280, 6944));
                        }
                    } else {
                        listEmptyList = Collections.emptyList();
                    }
                }
            }
            listEmptyList = arrayList;
        }
        if (!listEmptyList.isEmpty()) {
            arrayList2.removeAll(listEmptyList);
        }
        arrayList2.isEmpty();
        return (Size[]) arrayList2.toArray(new Size[0]);
    }

    public int q() {
        ch5 ch5Var = (ch5) this.c;
        if (ch5Var == null) {
            return 1;
        }
        Context context = ch5Var.a;
        FingerprintManager fingerprintManagerC = ah5.c(context);
        if (fingerprintManagerC == null || !ah5.e(fingerprintManagerC)) {
            return 12;
        }
        FingerprintManager fingerprintManagerC2 = ah5.c(context);
        return (fingerprintManagerC2 == null || !ah5.d(fingerprintManagerC2)) ? 11 : 0;
    }

    public void r() {
        ViewPropertyAnimator viewPropertyAnimator = (ViewPropertyAnimator) this.b;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            return;
        }
        Animation animation = (Animation) this.c;
        if (animation != null) {
            animation.cancel();
        }
    }

    public void s(Object obj, String str) {
        HashMap map = (HashMap) this.b;
        obj.getClass();
        map.put(str, obj);
        ((ArrayList) this.c).remove(str);
    }

    public void t() {
        switch (this.a) {
            case 8:
                HashMap map = (HashMap) this.c;
                List listS0 = o23.s0(map.keySet());
                map.clear();
                Iterator it = listS0.iterator();
                while (it.hasNext()) {
                    ((ob1) this.b).f.onRoomRemoved(new lj1((v2d) it.next()));
                }
                break;
            default:
                this.b = null;
                this.c = null;
                break;
        }
    }

    public c4d u(lr6 lr6Var) {
        s9e s9eVar;
        if (lr6Var == null) {
            return null;
        }
        if (((s4b) this.c) == null) {
            s9eVar = s9e.b;
        } else {
            s4b s4bVar = (s4b) this.c;
            Pair pair = new Pair(s4bVar.g, s4bVar.h.get(0));
            s9e s9eVar2 = s9e.b;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put((String) pair.first, pair.second);
            s9eVar = new s9e(arrayMap);
        }
        this.c = null;
        return new c4d(lr6Var, new Size(lr6Var.getWidth(), lr6Var.getHeight()), new xs1(new kg5(null, s9eVar, lr6Var.getImageInfo().getTimestamp())));
    }

    public void v(l24 l24Var) {
        synchronized (l24Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new p50(this, l24Var, 1));
        }
    }

    public og0 w() {
        zl3 zl3Var = new zl3();
        Context context = (Context) this.b;
        og0 og0Var = (og0) this.c;
        return new og0(3, new c6c[]{zl3Var, new jn(context, og0Var), new m54(), new qr4(16), new zl3(), new mn(context, og0Var, false, 9)});
    }

    @Override // defpackage.nm6
    public void writeTo(OutputStream outputStream) {
        FileInputStream fileInputStream = new FileInputStream((File) this.c);
        try {
            oyb.p(fileInputStream, outputStream, 8192);
            urd.l(fileInputStream, null);
        } finally {
        }
    }

    public ArrayList x(String str) {
        pec pecVarA = pec.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = (aec) this.b;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : cursorO.getString(0));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public q2d y(v2d v2dVar) {
        gj1 gj1Var = (gj1) ((HashMap) this.c).get(v2dVar);
        if (gj1Var != null) {
            return xie.I(gj1Var);
        }
        return null;
    }

    public ple z() {
        g2g g2gVar;
        try {
            if (((ple) this.c) == null) {
                x3g x3gVar = (x3g) this.b;
                Parcel parcelR = x3gVar.R(x3gVar.G0(), 25);
                IBinder strongBinder = parcelR.readStrongBinder();
                if (strongBinder == null) {
                    g2gVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    g2gVar = iInterfaceQueryLocalInterface instanceof g2g ? (g2g) iInterfaceQueryLocalInterface : new g2g(strongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 3);
                }
                parcelR.recycle();
                this.c = new ple(g2gVar);
            }
            return (ple) this.c;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public /* synthetic */ qe4(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ qe4(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public qe4(ob1 ob1Var) {
        this.a = 8;
        this.b = ob1Var;
        this.c = new HashMap();
    }

    public qe4(String str, n06 n06Var, s59 s59Var) {
        this.a = 3;
        this.c = str;
        this.b = n06Var;
    }

    public qe4(x3g x3gVar) {
        this.a = 20;
        new HashMap();
        new HashMap();
        a24.o(x3gVar);
        this.b = x3gVar;
    }

    public qe4(File file) {
        this.a = 21;
        this.b = "application/octet-stream";
        this.c = file;
    }

    public qe4(otf otfVar) {
        this.a = 12;
        this.b = (String) otfVar.a;
        this.c = (v2b) otfVar.b;
    }

    public qe4(ViewPropertyAnimator viewPropertyAnimator) {
        this.a = 1;
        this.b = viewPropertyAnimator;
        this.c = null;
    }

    public qe4(aec aecVar) {
        this.a = 0;
        this.b = aecVar;
        this.c = new sh(aecVar, 5);
    }

    public qe4(TranslateAnimation translateAnimation) {
        this.a = 1;
        this.b = null;
        this.c = translateAnimation;
    }

    public qe4(Context context) {
        this.a = 16;
        this.b = context;
        og0 og0Var = new og0(0, (byte) 0);
        this.c = og0Var;
        og0Var.z(context.getApplicationInfo().sourceDir);
    }

    public qe4(int i) {
        this.a = i;
        switch (i) {
            case 13:
                this.b = new HashMap();
                this.c = new ArrayList();
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                this.b = new HashSet();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                grd grdVarA = hrd.a(null);
                this.b = grdVarA;
                this.c = new t0c(grdVarA);
                break;
            case 19:
                break;
            case 29:
                this.b = new char[256];
                this.c = new byte[256];
                break;
            default:
                this.b = null;
                this.c = null;
                break;
        }
    }

    public qe4(String str) {
        this.a = 28;
        this.b = (ExtraSupportedOutputSizeQuirk) zf4.a.j(ExtraSupportedOutputSizeQuirk.class);
        this.c = new o15(str, 0);
    }

    public qe4(MediaCodec.CryptoInfo cryptoInfo) {
        this.a = 14;
        this.b = cryptoInfo;
        this.c = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public qe4(x3a x3aVar) {
        this.a = 6;
        int i = Build.VERSION.SDK_INT;
        Context context = (Context) x3aVar.b;
        this.b = wl0.b(context);
        this.c = i <= 29 ? new ch5(context) : null;
    }

    public qe4(IBinder iBinder, Bundle bundle) {
        this.a = 24;
        this.b = new Messenger(iBinder);
        this.c = bundle;
    }
}
