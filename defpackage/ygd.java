package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import com.google.android.gms.location.LocationAvailability;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import one.me.stickersshowcase.StickersShowcaseScreen;
import ru.ok.tamtam.upload.workers.UploadDraftMediaWorker;

/* loaded from: classes.dex */
public final class ygd implements f4e, fwd, n28, nl8, of3, jh7 {
    public Object a;

    public /* synthetic */ ygd(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.jh7
    public void a(Object obj) {
        ta6 ta6Var = (ta6) obj;
        ta6Var.getClass();
        boolean z = ((LocationAvailability) this.a).o < 1000;
        ta6Var.a.getClass();
        udd.p("wf6", "onLocationAvailability: %s", Boolean.valueOf(z));
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object next;
        o62 o62Var;
        j4a j4aVar;
        bt8 bt8Var = (bt8) obj;
        UploadDraftMediaWorker uploadDraftMediaWorker = (UploadDraftMediaWorker) this.a;
        uploadDraftMediaWorker.getClass();
        udd.p("UploadDraftMediaWorker", "onUploadUpdate %s", bt8Var);
        if (bt8Var.a.a()) {
            udd.q("UploadDraftMediaWorker", "onUploadSuccess: key = " + uploadDraftMediaWorker.d().a + ", messageUploadState = " + bt8Var);
            i22 i22VarB = uploadDraftMediaWorker.c().B(uploadDraftMediaWorker.d().a.a);
            if (i22VarB == null) {
                udd.s("UploadDraftMediaWorker", "onUploadSuccess: chat is null", null);
                return;
            }
            j4a j4aVar2 = i22VarB.b.f0;
            if (j4aVar2 == null) {
                udd.s("UploadDraftMediaWorker", "onUploadSuccess: draft is null", null);
                uploadDraftMediaWorker.C0 = gh7.a();
                return;
            }
            jj7 jj7VarA = j4aVar2.a();
            if (jj7VarA == null) {
                udd.s("UploadDraftMediaWorker", "onUploadSuccess: attaches is null", null);
                uploadDraftMediaWorker.C0 = gh7.a();
                return;
            }
            p10 p10VarI = jj7VarA.I();
            urd.N(p10VarI, uploadDraftMediaWorker.d().a.b, new iwe(bt8Var, 0));
            p10VarI.c();
            ((dm4) uploadDraftMediaWorker.X.getValue()).c(j4aVar2);
            t52 t52VarC = uploadDraftMediaWorker.c();
            long j = i22VarB.a;
            Long lB = j4aVar2.b();
            t52VarC.k(j, lB != null ? lB.longValue() : 0L, j4aVar2);
            for (zde zdeVar : ((jee) uploadDraftMediaWorker.Y.getValue()).i(Collections.singletonList(una.b1))) {
                tna tnaVar = zdeVar.f;
                if ((tnaVar instanceof bm4) && ((bm4) tnaVar).o == i22VarB.a) {
                    ((jee) uploadDraftMediaWorker.Y.getValue()).d(zdeVar.a);
                }
            }
            o1d.y((luf) uploadDraftMediaWorker.c.getValue());
            uploadDraftMediaWorker.C0 = gh7.b();
            return;
        }
        if (bt8Var.a.g != rxe.UPLOADING) {
            udd.s("UploadDraftMediaWorker", "onUploadUpdate: failed. Unknown upload state. key = " + uploadDraftMediaWorker.d().a + ", state = " + bt8Var, null);
            uploadDraftMediaWorker.e(new Throwable("Internal error. Unknown upload state"));
            return;
        }
        yl4 yl4Var = uploadDraftMediaWorker.d().a;
        udd.q("UploadDraftMediaWorker", "onUploadProgress: key = " + yl4Var + ", messageUploadState = " + bt8Var);
        i22 i22VarB2 = uploadDraftMediaWorker.c().B(uploadDraftMediaWorker.d().a.a);
        jj7 jj7VarA2 = (i22VarB2 == null || (o62Var = i22VarB2.b) == null || (j4aVar = o62Var.f0) == null) ? null : j4aVar.a();
        String str = uploadDraftMediaWorker.d().a.b;
        if (jj7VarA2 != null && jj7VarA2.v() > 0) {
            Iterator it = ((List) jj7VarA2.a).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (hhd.f(((o10) next).q, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null) {
                uploadDraftMediaWorker.B0 = bt8Var.a.e;
                i22 i22VarB3 = uploadDraftMediaWorker.c().B(yl4Var.a);
                if (i22VarB3 == null) {
                    udd.s("UploadDraftMediaWorker", "onUploadSuccess: chat is null", null);
                    uploadDraftMediaWorker.C0 = gh7.a();
                    return;
                }
                j4a j4aVar3 = i22VarB3.b.f0;
                if (j4aVar3 == null) {
                    udd.s("UploadDraftMediaWorker", "onUploadSuccess: draft is null", null);
                    uploadDraftMediaWorker.C0 = gh7.a();
                    return;
                }
                jj7 jj7VarA3 = j4aVar3.a();
                if (jj7VarA3 == null) {
                    udd.s("UploadDraftMediaWorker", "onUploadSuccess: attaches is null", null);
                    uploadDraftMediaWorker.C0 = gh7.a();
                    return;
                }
                p10 p10VarI2 = jj7VarA3.I();
                urd.N(p10VarI2, yl4Var.b, new iwe(bt8Var, 1));
                p10VarI2.c();
                ((dm4) uploadDraftMediaWorker.X.getValue()).c(j4aVar3);
                t52 t52VarC2 = uploadDraftMediaWorker.c();
                long j2 = i22VarB3.a;
                Long lB2 = j4aVar3.b();
                t52VarC2.k(j2, lB2 != null ? lB2.longValue() : 0L, j4aVar3);
                return;
            }
        }
        udd.p("UploadDraftMediaWorker", "cancelUploadIfAttachIsDeleted: chat or attach is deleted: attachLocalId =%s, chatId = %s", uploadDraftMediaWorker.d().a.b, Long.valueOf(uploadDraftMediaWorker.d().a.a));
        uploadDraftMediaWorker.i();
    }

    @Override // defpackage.n28
    public void b(long j, int i, int i2, int i3) throws MediaCodec.CryptoException {
        ((MediaCodec) this.a).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.n28
    public void c() {
    }

    @Override // defpackage.nl8
    public boolean d(pl8 pl8Var, MenuItem menuItem) {
        return false;
    }

    public void e(boolean z) {
        gx0 gx0Var = (gx0) this.a;
        gx0Var.Z0.log("OKRTCCall", "Screen capture has stopped, fast=" + z);
        gx0Var.w0.post(new t50(this, z, 14));
    }

    @Override // defpackage.fwd
    public void f(hud hudVar) {
        mv4 mv4Var = (mv4) ((z51) this.a).w0;
        mv4Var.getClass();
        k77[] k77VarArr = StickersShowcaseScreen.z0;
        sxd sxdVarM0 = ((StickersShowcaseScreen) mv4Var.b).m0();
        sxdVarM0.getClass();
        long j = hudVar.a;
        Long lValueOf = Long.valueOf(j);
        yr yrVar = sxdVarM0.B0;
        g37 g37Var = (g37) yrVar.get(lValueOf);
        if (g37Var == null || !g37Var.isActive()) {
            yrVar.put(Long.valueOf(j), taf.n(sxdVarM0, ((n3a) sxdVarM0.o).b(), null, new rxd(sxdVarM0, hudVar, null), 2));
        }
    }

    @Override // defpackage.n28
    public void flush() {
    }

    public boolean g(List list) {
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((eod) it.next()).c));
        }
        Set setW0 = o23.w0(arrayList);
        boolean z = !setW0.equals((Set) this.a);
        this.a = setW0;
        return z;
    }

    @Override // defpackage.n28
    public void i(int i, nw3 nw3Var, long j, int i2) throws MediaCodec.CryptoException {
        ((MediaCodec) this.a).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) nw3Var.i, j, i2);
    }

    @Override // defpackage.fwd
    public void m(ktd ktdVar) {
        mv4 mv4Var = (mv4) ((z51) this.a).w0;
        mv4Var.getClass();
        ixd ixdVar = ixd.c;
        k77[] k77VarArr = StickersShowcaseScreen.z0;
        StickersShowcaseScreen stickersShowcaseScreen = (StickersShowcaseScreen) mv4Var.b;
        stickersShowcaseScreen.getClass();
        k77 k77Var = StickersShowcaseScreen.z0[0];
        long jLongValue = ((Number) stickersShowcaseScreen.a.a(stickersShowcaseScreen)).longValue();
        ixdVar.P1().b(":stickers/preview?sticker_id=" + ktdVar.a + "&chat_id=" + jLongValue, null);
    }

    @Override // defpackage.f4e
    public String n() {
        return (String) this.a;
    }

    @Override // defpackage.f4e
    public void o(e4e e4eVar) {
    }

    @Override // defpackage.nl8
    public void r(pl8 pl8Var) {
        wle wleVar = (wle) this.a;
        boolean zP = wleVar.f.a.p();
        Window.Callback callback = wleVar.g;
        if (zP) {
            callback.onPanelClosed(108, pl8Var);
        } else if (callback.onPreparePanel(0, null, pl8Var)) {
            callback.onMenuOpened(108, pl8Var);
        }
    }

    @Override // defpackage.n28
    public void setParameters(Bundle bundle) {
        ((MediaCodec) this.a).setParameters(bundle);
    }

    @Override // defpackage.n28
    public void shutdown() {
    }

    @Override // defpackage.n28
    public void start() {
    }

    @Override // defpackage.fwd
    public void t(ktd ktdVar) {
        mv4 mv4Var = (mv4) ((z51) this.a).w0;
        mv4Var.getClass();
        k77[] k77VarArr = StickersShowcaseScreen.z0;
        sxd sxdVarM0 = ((StickersShowcaseScreen) mv4Var.b).m0();
        long j = sxdVarM0.b;
        if (j > 0) {
            ((luf) sxdVarM0.Z.getValue()).a(new u0d(new t0d(j, ktdVar.a, 1)));
            taf.o(sxdVarM0.y0, v03.b);
        }
        tt6 tt6Var = (tt6) hxd.a.getAccessor().e();
        if (tt6Var != null) {
            tt6Var.f(z3d.N(new st6(qt6.b, 1), new st6(qt6.Y, 1)), mnc.CHAT);
        }
    }

    public ygd() {
        this.a = qw4.a;
    }
}
