package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageWriter;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.imagepipeline.decoder.DecodeException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.sdk.transfer.domain.UploadException;

/* loaded from: classes2.dex */
public final /* synthetic */ class ph0 implements bid, au, of3, v37, kh7, lh7, m48, ld8, j26, l7e {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ ph0(int i, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = i;
        this.c = obj;
        this.o = obj2;
    }

    @Override // defpackage.l7e
    public Object a() {
        ((vxe) this.c).d.a((hb0) this.o, this.b + 1, false);
        return null;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 2:
                y52 y52Var = (y52) obj;
                ((t52) this.c).getClass();
                yr yrVar = new yr(0);
                for (Long l : (List) this.o) {
                    w52 w52Var = new w52();
                    w52Var.b = l.longValue();
                    w52Var.a = this.b;
                    yrVar.put(l, new x52(w52Var));
                }
                y52Var.R.putAll(yrVar);
                break;
            case 3:
                y52 y52Var2 = (y52) obj;
                a62 a62VarA = ((b62) this.c).a();
                a62VarA.a = this.b;
                b62 b62VarA = a62VarA.a();
                HashSet hashSet = e00.G0;
                Set set = (Set) this.o;
                if (hhd.f(hashSet, set)) {
                    y52Var2.q = b62VarA;
                    break;
                } else if (hhd.f(e00.H0, set)) {
                    y52Var2.r = b62VarA;
                    break;
                } else if (hhd.f(e00.I0, set)) {
                    y52Var2.s = b62VarA;
                    break;
                } else if (hhd.f(e00.J0, set)) {
                    y52Var2.t = b62VarA;
                    break;
                } else if (hhd.f(e00.K0, set)) {
                    y52Var2.u = b62VarA;
                    break;
                } else if (hhd.f(e00.L0, set)) {
                    y52Var2.v = b62VarA;
                    break;
                } else if (hhd.f(e00.M0, set)) {
                    y52Var2.w = b62VarA;
                    break;
                }
                break;
            default:
                bhe bheVar = (bhe) obj;
                int iOrdinal = ((sf7) this.o).ordinal();
                Spannable spannable = (Spannable) this.c;
                int i = this.b;
                if (iOrdinal == 1) {
                    spannable.setSpan(new pe6(bheVar.c, i), bheVar.a, bheVar.b, 33);
                    break;
                } else if (iOrdinal == 2) {
                    spannable.setSpan(new yo0(bheVar.c, i), bheVar.a, bheVar.b, 33);
                    break;
                } else if (iOrdinal == 3) {
                    spannable.setSpan(new efb(bheVar.c, i), bheVar.a, bheVar.b, 33);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        lr6 lr6Var;
        yr1 yr1Var = (yr1) this.c;
        yr1Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((List) this.o).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            zq1 zq1Var = yr1Var.d;
            if (!zHasNext) {
                zq1Var.z(arrayList2);
                return ct0.b(arrayList);
            }
            pw1 pw1Var = (pw1) it.next();
            w30 w30Var = new w30(pw1Var);
            ws1 ws1Var = null;
            int i = pw1Var.c;
            if (i == 5) {
                ewf ewfVar = zq1Var.l;
                if (!ewfVar.d && !ewfVar.c) {
                    try {
                        lr6Var = (lr6) ewfVar.b.d();
                    } catch (NoSuchElementException unused) {
                        lr6Var = null;
                    }
                    if (lr6Var != null) {
                        ewf ewfVar2 = zq1Var.l;
                        ewfVar2.getClass();
                        Image imageZ = lr6Var.Z();
                        ImageWriter imageWriter = ewfVar2.j;
                        if (imageWriter != null && imageZ != null) {
                            try {
                                imageWriter.queueInputImage(imageZ);
                                pq6 imageInfo = lr6Var.getImageInfo();
                                if (imageInfo instanceof xs1) {
                                    ws1Var = ((xs1) imageInfo).a;
                                }
                            } catch (IllegalStateException e) {
                                e.getMessage();
                            }
                        }
                    }
                }
            }
            if (ws1Var != null) {
                w30Var.h = ws1Var;
            } else {
                int i2 = (yr1Var.a != 3 || yr1Var.f) ? (i == -1 || i == 5) ? 2 : -1 : 4;
                if (i2 != -1) {
                    w30Var.c = i2;
                }
            }
            kp0 kp0Var = yr1Var.e;
            if (kp0Var.b && this.b == 0 && kp0Var.a) {
                fc9 fc9VarC = fc9.c();
                fc9VarC.j(js1.Q(CaptureRequest.CONTROL_AE_MODE), 3);
                w30Var.c(new js1(7, hga.a(fc9VarC)));
            }
            arrayList.add(hwf.f(new j9(yr1Var, 11, w30Var)));
            arrayList2.add(w30Var.d());
        }
    }

    @Override // defpackage.ld8
    public void b(ic8 ic8Var) {
        md8 md8Var = (md8) this.c;
        md8Var.getClass();
        c58 c58Var = (c58) this.o;
        if (TextUtils.isEmpty(c58Var.a)) {
            ez3.j0("onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        ch7 ch7VarK = md8Var.f.k(ic8Var, ws6.n(qa7.h(c58Var)));
        jn jnVar = new jn(md8Var, ic8Var, this.b);
        ch7VarK.c(new p36(ch7VarK, 0, jnVar), lh4.a);
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 7:
                o48 o48Var = (o48) this.c;
                m3d m3dVar = o48Var.k;
                m3dVar.getClass();
                int iF = m3dVar.a.f();
                int i2 = this.b;
                l68 l68Var = (l68) this.o;
                z48 z48Var = o48Var.c;
                if (iF < 2) {
                    nn6Var.E(z48Var, i, i2 + 1, l68Var.d(true));
                    nn6Var.L(z48Var, i, i2);
                    break;
                } else {
                    nn6Var.D0(z48Var, i, i2, l68Var.d(true));
                    break;
                }
            default:
                o48 o48Var2 = (o48) this.c;
                o48Var2.getClass();
                ts6 ts6VarI = ws6.i();
                int i3 = 0;
                while (true) {
                    List list = (List) this.o;
                    if (i3 >= list.size()) {
                        nn6Var.U(o48Var2.c, i, this.b, new it0(ts6VarI.j()));
                        break;
                    } else {
                        ts6VarI.a(((l68) list.get(i3)).d(true));
                        i3++;
                    }
                }
        }
    }

    @Override // defpackage.v37
    public void g(ax4 ax4Var, int i) throws Throwable {
        String str;
        String str2;
        long j;
        et6 et6VarO;
        c5b c5bVar;
        b13 b13Var;
        b13 b13VarR;
        int i2;
        t54 t54Var;
        int i3 = i;
        if (ax4Var != null) {
            h24 h24Var = (h24) this.c;
            z4b z4bVar = h24Var.c;
            ji0 ji0Var = (ji0) z4bVar;
            tr6 tr6Var = ji0Var.a;
            ax4Var.n0();
            ji0Var.putExtra(HasExtraData.KEY_IMAGE_FORMAT, ax4Var.c.a);
            Uri uri = tr6Var.b;
            ax4Var.z0 = uri != null ? uri.toString() : null;
            i24 i24Var = (i24) this.o;
            vl4 vl4Var = tr6Var.t;
            if (vl4Var == null) {
                vl4Var = i24Var.e;
            }
            boolean zL = ah0.l(i3, 16);
            if ((vl4Var == vl4.a || (vl4Var == vl4.b && !zL)) && (i24Var.f || !fye.e(tr6Var.b))) {
                ax4Var.w0 = n1g.i(tr6Var.j, tr6Var.i, ax4Var, this.b);
            }
            ji0Var.A0.v.getClass();
            int i4 = h24Var.h;
            ax4Var.n0();
            if ((ax4Var.c == o84.a || !ah0.b(i)) && !h24Var.f && ax4.m0(ax4Var)) {
                ax4Var.n0();
                boolean zF = hhd.f(ax4Var.c, o84.c);
                c5b c5bVar2 = h24Var.d;
                if (zF) {
                    ax4Var.n0();
                    long j2 = ax4Var.Y;
                    ax4Var.n0();
                    long j3 = ax4Var.Z;
                    gq6 gq6Var = h24Var.e;
                    if (j2 * j3 * mn0.b(gq6Var.a) > 104857600) {
                        ax4Var.n0();
                        int i5 = ax4Var.Y;
                        ax4Var.n0();
                        StringBuilder sbI = rf0.i("Image is too big to attempt decoding: w = ", i5, ", h = ", ax4Var.Z, ", pixel config = ");
                        sbI.append(gq6Var.a);
                        sbI.append(", max bitmap size = 104857600");
                        IllegalStateException illegalStateException = new IllegalStateException(sbI.toString());
                        c5bVar2.d(z4bVar, "DecodeProducer", illegalStateException, null);
                        h24Var.q(illegalStateException);
                        return;
                    }
                }
                ax4Var.n0();
                String str3 = ax4Var.c.a;
                String str4 = str3 == null ? "unknown" : str3;
                ax4Var.n0();
                int i6 = ax4Var.Y;
                ax4Var.n0();
                String str5 = i6 + "x" + ax4Var.Z;
                String strValueOf = String.valueOf(ax4Var.w0);
                boolean zA = ah0.a(i);
                boolean z = zA && !ah0.l(i3, 8);
                boolean zL2 = ah0.l(i3, 4);
                hbc hbcVar = ji0Var.a.i;
                if (hbcVar != null) {
                    str = hbcVar.a + "x" + hbcVar.b;
                } else {
                    str = "unknown";
                }
                try {
                    w37 w37Var = h24Var.g;
                    synchronized (w37Var) {
                        str2 = str4;
                        j = w37Var.i - w37Var.h;
                    }
                    String string = ((ji0) z4bVar).a.b.toString();
                    int iO = (z || zL2) ? ax4Var.o() : h24Var.n(ax4Var);
                    et6VarO = (z || zL2) ? et6.d : h24Var.o();
                    c5bVar2.j(z4bVar, "DecodeProducer");
                    try {
                        b13VarR = h24Var.r(ax4Var, iO, et6VarO);
                    } catch (DecodeException e) {
                        c5bVar = c5bVar2;
                        try {
                            ax4 ax4Var2 = e.a;
                            m75.m("ProgressiveDecoder", "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e.getMessage(), string, ax4Var2.m(), Integer.valueOf(ax4Var2.o()));
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            b13Var = null;
                            c5bVar.d(z4bVar, "DecodeProducer", e, h24Var.m(b13Var, j, et6VarO, zA, str2, str5, str, strValueOf));
                            h24Var.q(e);
                            ax4.d(ax4Var);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        c5bVar = c5bVar2;
                        b13Var = null;
                        c5bVar.d(z4bVar, "DecodeProducer", e, h24Var.m(b13Var, j, et6VarO, zA, str2, str5, str, strValueOf));
                        h24Var.q(e);
                        ax4.d(ax4Var);
                    }
                    try {
                        if (ax4Var.w0 != 1) {
                            i3 |= 16;
                        }
                        i2 = i3;
                    } catch (Exception e4) {
                        e = e4;
                        c5bVar = c5bVar2;
                        b13Var = b13VarR;
                        c5bVar.d(z4bVar, "DecodeProducer", e, h24Var.m(b13Var, j, et6VarO, zA, str2, str5, str, strValueOf));
                        h24Var.q(e);
                        ax4.d(ax4Var);
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    c5bVar2.a(z4bVar, "DecodeProducer", h24Var.m(b13VarR, j, et6VarO, zA, str2, str5, str, strValueOf));
                    h24Var.t(ax4Var, b13VarR, i4);
                    nfc nfcVar = (nfc) h24Var.i.j.b;
                    if (b13VarR == null) {
                        t54Var = null;
                    } else {
                        jk9 jk9Var = e13.X;
                        nfcVar.j();
                        boolean z2 = b13VarR instanceof Bitmap;
                        t54Var = new t54(b13VarR, jk9Var, nfcVar, null, true);
                    }
                    try {
                        h24Var.s(ah0.a(i2));
                        h24Var.b.g(i2, t54Var);
                        ax4.d(ax4Var);
                    } finally {
                        e13.S(t54Var);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ax4.d(ax4Var);
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.kh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 5:
                gya gyaVar = (gya) obj;
                gyaVar.getClass();
                gyaVar.C((iya) this.c, (iya) this.o, this.b);
                break;
            default:
                hya hyaVar = (hya) obj;
                int i = this.b;
                hyaVar.p(i);
                hyaVar.q((jya) this.c, (jya) this.o, i);
                break;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        Object objY;
        switch (this.a) {
            case 0:
                ((nt7) this.c).i.getClass();
                Resources resources = ((Context) this.o).getResources();
                int i = this.b;
                InputStream inputStreamOpenRawResource = resources.openRawResource(i);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY];
                    while (true) {
                        try {
                            int i2 = inputStreamOpenRawResource.read(bArr, 0, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
                            if (i2 == -1) {
                                try {
                                    inputStreamOpenRawResource.close();
                                } catch (IOException unused) {
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException unused2) {
                                }
                                ihdVar.a(new ut7(new tt7(new String(byteArrayOutputStream.toByteArray(), "UTF-8"))));
                                return;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                        } finally {
                        }
                    }
                } catch (IOException e) {
                    throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e.toString());
                }
            default:
                k3e k3eVar = (k3e) this.c;
                ArrayList arrayList = k3eVar.p;
                if (arrayList.isEmpty() && k3eVar.e()) {
                    long j = k3eVar.n.a;
                    zo0 zo0Var = k3eVar.d;
                    zo0Var.getClass();
                    try {
                        objY = lp.y(((mg5) zo0Var.a).e(j));
                    } catch (Exception e2) {
                        udd.p("zo0", "Failed to load botCommands, chatId = %d, exception message = %s", Long.valueOf(j), e2.getMessage());
                    }
                    ap0 ap0Var = objY != null ? (ap0) objY : null;
                    if (ap0Var != null) {
                        List list = ap0Var.a;
                        Map map = ap0Var.b;
                        gvf gvfVar = k3eVar.f;
                        HashMap map2 = (HashMap) map;
                        gvfVar.getClass();
                        List listEmptyList = list == null ? Collections.emptyList() : ek8.M(list, new j9(gvfVar, 3, map2));
                        synchronized (k3eVar) {
                            k3eVar.p.clear();
                            k3eVar.p.addAll(listEmptyList);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(k3eVar.e.f((String) this.o, this.b, new ArrayList(arrayList), k3eVar.c()));
                if (ihdVar.h()) {
                    return;
                }
                ihdVar.a(arrayList2);
                return;
        }
    }

    public /* synthetic */ ph0(b62 b62Var, int i, aw2 aw2Var, Set set) {
        this.a = 3;
        this.c = b62Var;
        this.b = i;
        this.o = set;
    }

    public /* synthetic */ ph0(i2c i2cVar, List list) {
        this.a = 11;
        this.c = i2cVar;
        this.b = 10;
        this.o = list;
    }

    public /* synthetic */ ph0(Object obj, int i, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
        this.o = obj2;
    }

    public /* synthetic */ ph0(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.o = obj2;
        this.b = i;
    }

    @Override // defpackage.j26
    /* renamed from: apply, reason: collision with other method in class */
    public Object mo45apply(Object obj) {
        qxe qxeVar;
        Object obj2 = this.o;
        int i = this.b;
        Object obj3 = this.c;
        int i2 = 3;
        switch (this.a) {
            case 11:
                List list = (List) obj;
                i2c i2cVar = (i2c) obj3;
                i2cVar.getClass();
                int size = list.size();
                n73 n73VarJ = ms9.j(list);
                if (size == i) {
                    return n73VarJ;
                }
                udd.q("i2c", "getRecentContactsOldWay");
                return new ts9(new ys9((ms9) new n73(i2, new nv9[]{n73VarJ, new ps9(ms9.j((List) obj2), new h2c(i2cVar, i2), 1).i(new lpa(9), Integer.MAX_VALUE)}), (j26) z3d.g, an5.a, 2), new lpa(5)).s(i);
            default:
                pm6 pm6Var = (pm6) obj;
                ((ewe) obj3).getClass();
                boolean z = pm6Var.a;
                qxe qxeVar2 = null;
                wve wveVar = (wve) obj2;
                String str = pm6Var.b;
                if (z && (i == 3 || sxe.a(i) || i == 7)) {
                    String strV = z3d.v(str);
                    if (!r1g.p(strV)) {
                        pxe pxeVar = new pxe();
                        pxeVar.a = strV;
                        qxeVar = new qxe(pxeVar);
                        qxeVar2 = qxeVar;
                    }
                } else if (z && sxe.b(i)) {
                    if (!r1g.p(str)) {
                        String strB = z3d.B(str);
                        if (r1g.p(strB)) {
                            udd.s("ewe", str, null);
                        } else {
                            pxe pxeVar2 = new pxe();
                            pxeVar2.a = strB;
                            qxeVar = new qxe(pxeVar2);
                            qxeVar2 = qxeVar;
                        }
                    }
                } else {
                    qxeVar2 = wveVar.h;
                }
                if (z && qxeVar2 == null) {
                    throw new UploadException("upload failed. no upload result on finished upload");
                }
                if (z && r1g.p(qxeVar2.a) && qxeVar2.b <= 0) {
                    throw new UploadException("upload failed. token and attachId are empty");
                }
                long j = pm6Var.d;
                if (j != 0) {
                    vve vveVarB = wveVar.b();
                    vveVarB.h = qxeVar2;
                    vveVarB.g = z ? rxe.UPLOADED : rxe.UPLOADING;
                    vveVarB.e = pm6Var.c;
                    vveVarB.f = j;
                    return new wve(vveVarB);
                }
                throw new UploadException("upload failed. file has zero size");
        }
    }
}
