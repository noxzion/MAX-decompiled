package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public class m54 implements o20, i83, dfe, c4e, z18, x89, c6c {
    public static m54 a;
    public static final m54 b = new m54();
    public static final m54 c = new m54();
    public static final m54 o = new m54();
    public static final m54 X = new m54();
    public static final m54 Y = new m54();

    public static ArrayList g(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(j((le1) entry.getKey(), (vl1) entry.getValue()));
        }
        return arrayList;
    }

    public static aze j(le1 le1Var, vl1 vl1Var) {
        lge lgeVar = new lge(vl1Var.getName());
        ub0 ub0Var = new ub0(vl1Var.getName(), le1Var.a);
        String strQ = vl1Var.q();
        if (strQ == null) {
            strQ = "";
        }
        return new aze(lgeVar, ub0Var, strQ, le1Var);
    }

    public static byte[] k(long j, List list) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uw3 uw3Var = (uw3) it.next();
            Bundle bundleB = uw3Var.b();
            Bitmap bitmap = uw3Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                oyb.k(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                bundleB.putByteArray(uw3.w, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(bundleB);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static jt4 n(int i) {
        Object next;
        pz4 pz4Var = jt4.x0;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((jt4) next).a == i) {
                break;
            }
        }
        jt4 jt4Var = (jt4) next;
        return jt4Var == null ? jt4.Y : jt4Var;
    }

    public static synchronized m54 p() {
        try {
            if (a == null) {
                a = new m54();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static int q(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return 7000;
            default:
                switch (i) {
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return 3062500;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        return 8000;
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        return 256000;
                    case LangUtils.HASH_SEED /* 17 */:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public static lee s(int i) {
        Object next;
        lee.b.getClass();
        Iterator it = lee.Z.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((lee) next).a == i) {
                break;
            }
        }
        lee leeVar = (lee) next;
        if (leeVar != null) {
            return leeVar;
        }
        throw new IllegalArgumentException(rf0.f(i, "No such value ", " for TaskStatus"));
    }

    public static una t(int i) {
        Object next;
        una.b.getClass();
        Iterator it = una.i1.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((una) next).a == i) {
                break;
            }
        }
        una unaVar = (una) next;
        if (unaVar != null) {
            return unaVar;
        }
        throw new IllegalArgumentException(rf0.f(i, "No such value ", " for PersistableTaskType"));
    }

    @Override // defpackage.z18, defpackage.a28
    public long a() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.z18, defpackage.a28
    public long b() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.c4e
    public d4e c(lga lgaVar) {
        return new wz5((Context) lgaVar.c, (String) lgaVar.o, (ope) lgaVar.X, lgaVar.a, lgaVar.b);
    }

    @Override // defpackage.dfe
    public int d(int i, CharSequence charSequence) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            char c2 = 2;
            if (i2 >= i) {
                return z ? 1 : 2;
            }
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            efe efeVar = gfe.a;
            if (directionality == 0) {
                c2 = 1;
            } else if (directionality == 1 || directionality == 2) {
                c2 = 0;
            }
            if (c2 == 0) {
                return 0;
            }
            if (c2 == 1) {
                z = true;
            }
            i2++;
        }
    }

    public Object e(Object obj) throws ImageCaptureException {
        i25 i25Var;
        ja0 ja0Var = (ja0) obj;
        lr6 lr6Var = ja0Var.b;
        s4b s4bVar = ja0Var.a;
        if (am7.u(lr6Var.k0())) {
            try {
                rt0 rt0Var = i25.b;
                ByteBuffer byteBufferE = lr6Var.v()[0].E();
                byteBufferE.rewind();
                byte[] bArr = new byte[byteBufferE.capacity()];
                byteBufferE.get(bArr);
                i25Var = new i25(new v25(new ByteArrayInputStream(bArr)));
                lr6Var.v()[0].E().rewind();
            } catch (IOException e) {
                throw new ImageCaptureException("Failed to extract EXIF data.", e);
            }
        } else {
            i25Var = null;
        }
        if (((ImageCaptureRotationOptionQuirk) wf4.a.j(ImageCaptureRotationOptionQuirk.class)) != null) {
            z80 z80Var = pw1.i;
        } else if (am7.u(lr6Var.k0())) {
            e07.o(i25Var, "JPEG image must have exif.");
            Size size = new Size(lr6Var.getWidth(), lr6Var.getHeight());
            int iA = s4bVar.c - i25Var.a();
            Size size2 = hqe.c(hqe.i(iA)) ? new Size(size.getHeight(), size.getWidth()) : size;
            Matrix matrixA = hqe.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), iA, false);
            RectF rectF = new RectF(s4bVar.b);
            matrixA.mapRect(rectF);
            rectF.sort();
            Rect rect = new Rect();
            rectF.round(rect);
            int iA2 = i25Var.a();
            Matrix matrix = new Matrix(s4bVar.e);
            matrix.postConcat(matrixA);
            ws1 cqcVar = lr6Var.getImageInfo() instanceof xs1 ? ((xs1) lr6Var.getImageInfo()).a : new cqc();
            lr6Var.k0();
            return new ea0(lr6Var, i25Var, lr6Var.k0(), size2, rect, iA2, matrix, cqcVar);
        }
        Rect rect2 = s4bVar.b;
        ws1 cqcVar2 = lr6Var.getImageInfo() instanceof xs1 ? ((xs1) lr6Var.getImageInfo()).a : new cqc();
        int i = s4bVar.c;
        Matrix matrix2 = s4bVar.e;
        Size size3 = new Size(lr6Var.getWidth(), lr6Var.getHeight());
        if (am7.u(lr6Var.k0())) {
            e07.o(i25Var, "JPEG image must have Exif.");
        }
        return new ea0(lr6Var, i25Var, lr6Var.k0(), size3, rect2, i, matrix2, cqcVar2);
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        long J = 0;
        try {
            J = jjd.J(ws8Var, 0L);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
        }
        return Long.valueOf(J);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(ld0.class, Executor.class)));
    }

    @Override // defpackage.c6c
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, ild[] ildVarArr) {
        hld hldVar;
        String message;
        if (!(unsatisfiedLinkError instanceof hld) || (unsatisfiedLinkError instanceof gld) || (message = (hldVar = (hld) unsatisfiedLinkError).getMessage()) == null || (!message.contains("/app/") && !message.contains("/mnt/"))) {
            return false;
        }
        Objects.toString(unsatisfiedLinkError);
        String str = hldVar.a;
        if (str != null) {
            ", retrying for specific library ".concat(str);
        }
        for (ild ildVar : ildVarArr) {
            if (ildVar instanceof je0) {
                je0 je0Var = (je0) ildVar;
                try {
                    je0Var.getClass();
                    je0Var.d(2);
                } catch (Exception unused) {
                    je0Var.getClass();
                    return false;
                }
            }
        }
        return true;
    }

    public zm0 l(tr6 tr6Var, Object obj) {
        zm0 zm0Var = new zm0(m(tr6Var.b).toString(), tr6Var.i, tr6Var.j, tr6Var.h, null, null);
        zm0Var.g = obj;
        return zm0Var;
    }

    public Uri m(Uri uri) {
        return uri;
    }

    @Override // defpackage.z18
    public boolean next() {
        return false;
    }

    public ngd o(Uri uri) {
        return new ngd(m(uri).toString());
    }

    public zm0 r(tr6 tr6Var, Object obj) {
        ov0 ov0Var;
        String name;
        k1b k1bVar = tr6Var.q;
        if (k1bVar != null) {
            ov0 ov0VarB = k1bVar.b();
            name = k1bVar.getClass().getName();
            ov0Var = ov0VarB;
        } else {
            ov0Var = null;
            name = null;
        }
        zm0 zm0Var = new zm0(m(tr6Var.b).toString(), tr6Var.i, tr6Var.j, tr6Var.h, ov0Var, name);
        zm0Var.g = obj;
        return zm0Var;
    }
}
