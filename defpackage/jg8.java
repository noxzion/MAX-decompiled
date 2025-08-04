package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import androidx.work.WorkRequest;
import com.facebook.common.file.FileUtils$ParentDirNotFoundException;
import com.facebook.common.file.FileUtils$RenameException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import one.me.sdk.media.transformer.MediaTransformException;
import org.apache.http.client.methods.HttpPost;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.shared.BinderNotFoundValueException;

/* loaded from: classes2.dex */
public final class jg8 implements k13, of3, p0c, ne8 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ jg8(int i) {
        this.a = i;
    }

    public static void A(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void B(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static ArrayList u(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(os.a);
        arrayList2.add(os.c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                    if (os.a(size, (Rational) it2.next(), hjd.c)) {
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public static Rational w(int i, boolean z) {
        if (i == 0) {
            return z ? os.a : os.b;
        }
        if (i != 1) {
            return null;
        }
        return z ? os.c : os.d;
    }

    public static HashMap x(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = u(arrayList).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (os.a(size, rational, hjd.c)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public void C() {
        Integer num;
        c83 c83Var = (c83) this.c;
        ArrayList arrayList = c83Var.d;
        String str = (String) this.b;
        if (!arrayList.contains(str) && (num = (Integer) c83Var.b.remove(str)) != null) {
            c83Var.a.remove(num);
        }
        c83Var.e.remove(str);
        LinkedHashMap linkedHashMap = c83Var.f;
        if (linkedHashMap.containsKey(str)) {
            Objects.toString(linkedHashMap.get(str));
            linkedHashMap.remove(str);
        }
        Bundle bundle = c83Var.g;
        if (bundle.containsKey(str)) {
            Objects.toString((h8) ek8.E(bundle, str, h8.class));
            bundle.remove(str);
        }
        hr1.r(c83Var.c.get(str));
    }

    public void D(j9 j9Var) throws IOException {
        File file = (File) this.c;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                gv3 gv3Var = new gv3(fileOutputStream);
                gv3Var.a = 0L;
                InputStream inputStreamN = ((ax4) j9Var.b).n();
                if (inputStreamN == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                ((ys0) j9Var.c).c.j(inputStreamN, gv3Var);
                gv3Var.flush();
                long j = gv3Var.a;
                fileOutputStream.close();
                if (file.length() == j) {
                    return;
                }
                long length = file.length();
                StringBuilder sbK = hr1.k(j, "File was not written completely. Expected: ", ", found: ");
                sbK.append(length);
                throw new l64(sbK.toString());
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            gk9 gk9Var = ((m64) this.o).d;
            int i = m64.g;
            gk9Var.getClass();
            throw e;
        }
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        Object obj2 = this.b;
        if (obj2 != null) {
            return obj2;
        }
        try {
            Object objInvoke = ((s16) this.c).invoke();
            this.b = objInvoke;
            ((b75) this.o).b.add(new a75(objInvoke, new gz3(7, this)));
            return objInvoke;
        } catch (Throwable th) {
            throw new BinderNotFoundValueException("could not extract value for name ".concat(k77Var.getName()), th);
        }
    }

    @Override // defpackage.ne8
    public void a(yfd yfdVar) {
        ((ajb) this.b).c(yfdVar);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        udd.s(ck4.i, "MsgGetCmd failed", (Throwable) obj);
        ((ck4) this.c).c((i22) this.b, (nzc) this.o);
    }

    @Override // defpackage.k13
    public w54 b(xu5 xu5Var, Surface surface, boolean z) {
        w54 w54VarB = ((k13) this.c).b(xu5Var, surface, z);
        this.o = w54VarB.b();
        return w54VarB;
    }

    @Override // defpackage.ne8
    public void c(yfd yfdVar) {
        ((ne8) this.c).c(yfdVar);
    }

    @Override // defpackage.k13
    public w54 d(xu5 xu5Var) {
        w54 w54VarD = ((k13) this.c).d(xu5Var);
        this.b = w54VarD.b();
        return w54VarD;
    }

    public void e(kqe kqeVar) {
        String str = (String) this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Transformer.abortSafely, cancel transformer", null);
        }
        try {
            kqeVar.c();
        } catch (Throwable th) {
            udd.S((String) this.b, "Transformer.abortSafely, failed to cancel transformer", th);
        }
    }

    public void f(int i, String str) {
        h(String.valueOf(i), str);
    }

    public void g(String str, boolean z) {
        h(String.valueOf(z), str);
    }

    public void h(Object obj, String str) {
        ul7 ul7Var = new ul7();
        ((ul7) this.o).c = ul7Var;
        this.o = ul7Var;
        ul7Var.b = obj;
        ul7Var.a = str;
    }

    public z90 i() {
        String strG = ((mb0) this.c) == null ? " videoSpec" : "";
        if (((n80) this.b) == null) {
            strG = strG.concat(" audioSpec");
        }
        if (((Integer) this.o) == null) {
            strG = hr1.g(strG, " outputFormat");
        }
        if (strG.isEmpty()) {
            return new z90((mb0) this.c, (n80) this.b, ((Integer) this.o).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public void j(kqe kqeVar) {
        try {
            kqeVar.g();
            qh7 qh7Var = kqeVar.f;
            qh7Var.g();
            qh7Var.d.clear();
        } catch (Throwable th) {
            udd.S((String) this.b, "Transformer.cleanupSafely, failed to cleanup transformer", th);
        }
    }

    public bd5 k() throws FileUtils$RenameException {
        m64 m64Var = (m64) this.o;
        m64Var.e.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileH = m64Var.h((String) this.b);
        try {
            d8.A((File) this.c, fileH);
            if (fileH.exists()) {
                fileH.setLastModified(jCurrentTimeMillis);
            }
            return new bd5(fileH);
        } catch (FileUtils$RenameException e) {
            Throwable cause = e.getCause();
            if (cause != null && !(cause instanceof FileUtils$ParentDirNotFoundException)) {
                boolean z = cause instanceof FileNotFoundException;
            }
            int i = m64.g;
            m64Var.d.getClass();
            throw e;
        }
    }

    public j93 l(gg8 gg8Var, hs4 hs4Var) {
        int i = 0;
        ts6 ts6Var = new ts6(4);
        ts6Var.a(hs4Var);
        ts6Var.b(new hs4[0]);
        e8c e8cVarJ = ts6Var.j();
        oyb.c("The composition must contain at least one EditedMediaItemSequence.", !e8cVarJ.isEmpty());
        ws6 ws6VarJ = ws6.j(e8cVarJ);
        lk9 lk9Var = lk9.Z;
        qs4 qs4Var = qs4.c;
        yf8 yf8Var = (yf8) this.c;
        if (yf8Var.j && yf8Var.k) {
            gg8Var.e = 0;
        } else {
            i = 2;
            gg8Var.e = 2;
        }
        return new j93(ws6VarJ, lk9Var, qs4Var, false, false, false, i, false);
    }

    public gs4 m(l68 l68Var) {
        qs4 qs4Var = qs4.c;
        yf8 yf8Var = (yf8) this.c;
        boolean z = yf8Var.i;
        ete.l(4, "initialCapacity");
        Object[] objArr = new Object[4];
        objArr[0] = u2b.e(yf8Var.d, yf8Var.e);
        return new gs4(l68Var, z, false, false, -9223372036854775807L, -2147483647, new qs4(hw4.a, ws6.h(1, objArr)));
    }

    public m74 n(gg8 gg8Var) {
        gg8Var.d = 1;
        int i = ((yf8) this.c).f;
        v3f v3fVar = new v3f(i > 0 ? i : -1, 1, -1, -1, 1.0f, -1, -1, false);
        m74 m74Var = new m74((Context) this.o);
        m74Var.c = v3fVar;
        m74Var.o = false;
        return new m74(m74Var);
    }

    public l68 o(k58 k58Var) {
        a68 a68Var;
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        List listEmptyList = Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        yf8 yf8Var = (yf8) this.c;
        Uri uri = yf8Var.b;
        if (k58Var != null) {
            long j = k58Var.a;
            if (j != -9223372036854775807L) {
                float f = yf8Var.g;
                if (f != 0.0f || yf8Var.h != 1.0f) {
                    float f2 = j;
                    float f3 = f * f2;
                    float f4 = f2 * yf8Var.h;
                    r58 r58Var2 = new r58();
                    r58Var2.f((long) f3);
                    r58Var2.d((long) f4);
                    r58Var = new t58(r58Var2).a();
                }
            }
        }
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        if (uri != null) {
            a68Var = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, null, e8cVar, null, -9223372036854775807L);
        } else {
            a68Var = null;
        }
        return new l68("", new v58(r58Var), a68Var, new z58(x58Var), z78.J, d68Var);
    }

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        if (obj2 == null) {
            this.b = null;
        }
    }

    public kqe p(m74 m74Var, ig8 ig8Var) {
        String strL;
        String strL2;
        Context applicationContext = ((Context) this.o).getApplicationContext();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        gf6 gf6Var = new gf6(9);
        qc4 qc4VarBuild = new DefaultVideoFrameProcessor$Factory$Builder().build();
        applicationContext.getApplicationContext();
        lhd lhdVar = new lhd(13, (byte) 0);
        Looper looperW = oze.w();
        qh7 qh7Var = new qh7(looperW, z7e.a, new kce(26));
        qh7Var.g();
        qh7Var.d.clear();
        qh7Var.a(ig8Var);
        if (((yf8) this.c).k) {
            strL = null;
        } else {
            strL = c49.l("video/avc");
            oyb.c("Not a video MIME type: " + strL, c49.k(strL));
        }
        if (strL != null) {
            strL2 = c49.l(strL);
            oyb.c("Not a video MIME type: " + strL2, strL2 == null || c49.k(strL2));
        } else {
            strL2 = null;
        }
        iqe iqeVar = new iqe(null, -1, 0, strL2);
        le4 le4Var = (le4) lhdVar.b;
        String str = iqeVar.b;
        if (str != null) {
            oyb.j("Unsupported sample MIME type ".concat(str), le4Var.b(c49.g(str)).contains(str));
        }
        String str2 = iqeVar.c;
        if (str2 != null) {
            oyb.j("Unsupported sample MIME type ".concat(str2), le4Var.b(c49.g(str2)).contains(str2));
        }
        return new kqe(applicationContext, iqeVar, WorkRequest.MIN_BACKOFF_MILLIS, qh7Var, gf6Var, qc4VarBuild, m74Var, lhdVar, looperW);
    }

    public void q(gg8 gg8Var, j93 j93Var) {
        String str = (String) this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "executeWithMainLooper", null);
        }
        String str2 = ((yf8) this.c).c;
        Handler handler = new Handler(Looper.getMainLooper());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ig8 ig8Var = new ig8(gg8Var, this, countDownLatch, 1);
        final kqe kqeVarP = p(n(gg8Var), ig8Var);
        if (!handler.post(new co1(this, kqeVarP, j93Var, str2, ig8Var, 6))) {
            gg8Var.a(new MediaTransformException("Failed to start media transform on main loop", null));
            final int i = 0;
            if (handler.post(new Runnable(this) { // from class: hg8
                public final /* synthetic */ jg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            this.b.j(kqeVarP);
                            break;
                        case 1:
                            this.b.j(kqeVarP);
                            break;
                        default:
                            this.b.e(kqeVarP);
                            break;
                    }
                }
            })) {
                return;
            }
            String str3 = (String) this.b;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.Z, str3, "executeWithMainLooper, failed to cleanup transformer on main loop", null);
                return;
            }
            return;
        }
        yf8 yf8Var = (yf8) this.c;
        yf8Var.getClass();
        bg8 bg8Var = new bg8(handler, kqeVarP, 500L, 300000L, (e98) yf8Var.l);
        bg8Var.b();
        String str4 = (String) this.b;
        fn6 fn6Var3 = udd.e;
        if (fn6Var3 != null && fn6Var3.c()) {
            fn6Var3.d(tn7.X, str4, "executeWithMainLooper, waiting for completion ...", null);
        }
        try {
            try {
                countDownLatch.await();
                String str5 = (String) this.b;
                fn6 fn6Var4 = udd.e;
                if (fn6Var4 != null && fn6Var4.c()) {
                    fn6Var4.d(tn7.X, str5, "executeWithMainLooper, completed", null);
                }
                bg8Var.a();
                final int i2 = 1;
                if (handler.post(new Runnable(this) { // from class: hg8
                    public final /* synthetic */ jg8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                this.b.j(kqeVarP);
                                break;
                            case 1:
                                this.b.j(kqeVarP);
                                break;
                            default:
                                this.b.e(kqeVarP);
                                break;
                        }
                    }
                })) {
                    return;
                }
                String str6 = (String) this.b;
                fn6 fn6Var5 = udd.e;
                if (fn6Var5 != null && fn6Var5.c()) {
                    fn6Var5.d(tn7.Z, str6, "executeWithMainLooper, failed to cleanup transformer on main loop", null);
                }
            } catch (InterruptedException e) {
                gg8Var.a(new MediaTransformException("Waiting for media transform completion interrupted", e));
                final int i3 = 2;
                if (!handler.post(new Runnable(this) { // from class: hg8
                    public final /* synthetic */ jg8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                this.b.j(kqeVarP);
                                break;
                            case 1:
                                this.b.j(kqeVarP);
                                break;
                            default:
                                this.b.e(kqeVarP);
                                break;
                        }
                    }
                })) {
                    String str7 = (String) this.b;
                    fn6 fn6Var6 = udd.e;
                    if (fn6Var6 != null && fn6Var6.c()) {
                        fn6Var6.d(tn7.Z, str7, "executeWithMainLooper, failed to abort media transformer on main loop", null);
                    }
                }
                bg8Var.a();
                final int i4 = 1;
                if (handler.post(new Runnable(this) { // from class: hg8
                    public final /* synthetic */ jg8 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                this.b.j(kqeVarP);
                                break;
                            case 1:
                                this.b.j(kqeVarP);
                                break;
                            default:
                                this.b.e(kqeVarP);
                                break;
                        }
                    }
                })) {
                    return;
                }
                String str8 = (String) this.b;
                fn6 fn6Var7 = udd.e;
                if (fn6Var7 != null && fn6Var7.c()) {
                    fn6Var7.d(tn7.Z, str8, "executeWithMainLooper, failed to cleanup transformer on main loop", null);
                }
            }
        } catch (Throwable th) {
            bg8Var.a();
            final int i5 = 1;
            if (!handler.post(new Runnable(this) { // from class: hg8
                public final /* synthetic */ jg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i5) {
                        case 0:
                            this.b.j(kqeVarP);
                            break;
                        case 1:
                            this.b.j(kqeVarP);
                            break;
                        default:
                            this.b.e(kqeVarP);
                            break;
                    }
                }
            })) {
                String str9 = (String) this.b;
                fn6 fn6Var8 = udd.e;
                if (fn6Var8 != null && fn6Var8.c()) {
                    fn6Var8.d(tn7.Z, str9, "executeWithMainLooper, failed to cleanup transformer on main loop", null);
                }
            }
            throw th;
        }
    }

    public bk9 r() {
        y76 y76Var = bk9.a;
        String string = s().getString("nightmode", "");
        y76Var.getClass();
        List listP0 = h0e.p0(string, new char[]{','});
        boolean zIsEmpty = listP0.isEmpty();
        ak9 ak9Var = ak9.b;
        if (zIsEmpty) {
            return ak9Var;
        }
        String str = (String) o23.V(listP0);
        switch (str.hashCode()) {
            case -1609594047:
                return !str.equals("enabled") ? ak9Var : yj9.b;
            case -887328209:
                str.equals("system");
                return ak9Var;
            case -697920873:
                if (!str.equals("schedule")) {
                    return ak9Var;
                }
                int i = zp4.o;
                int i2 = Integer.parseInt((String) listP0.get(1));
                eq4 eq4Var = eq4.MINUTES;
                return new zj9(mt0.P(i2, eq4Var), mt0.P(Integer.parseInt((String) listP0.get(2)), eq4Var));
            case 3005871:
                return !str.equals("auto") ? ak9Var : new wj9(Integer.parseInt((String) listP0.get(1)));
            case 270940796:
                return !str.equals("disabled") ? ak9Var : xj9.b;
            default:
                return ak9Var;
        }
    }

    public SharedPreferences s() {
        return (SharedPreferences) ((t97) this.c).getValue();
    }

    public hbc t(int i, int i2, boolean z) {
        int i3;
        int iIntValue = ((Number) ((r7e) this.b).getValue()).intValue();
        int iIntValue2 = ((Number) ((r7e) this.c).getValue()).intValue();
        if (!z) {
            iIntValue = iIntValue2;
        }
        if (i2 * i < iIntValue * iIntValue) {
            return null;
        }
        if (i2 <= iIntValue && i <= iIntValue) {
            return null;
        }
        if (i2 > i) {
            int i4 = iIntValue;
            iIntValue = (int) ((i / i2) * iIntValue);
            i3 = i4;
        } else {
            i3 = (int) ((i2 / i) * iIntValue);
        }
        return new hbc(0.0f, iIntValue, i3, 12);
    }

    public String toString() {
        switch (this.a) {
            case 11:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                ul7 ul7Var = (ul7) ((ul7) this.c).c;
                String str = "";
                while (ul7Var != null) {
                    Object obj = ul7Var.b;
                    sb.append(str);
                    String str2 = (String) ul7Var.a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    ul7Var = (ul7) ul7Var.c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList v(defpackage.pye r13) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg8.v(pye):java.util.ArrayList");
    }

    public void y(Object obj) {
        c83 c83Var = (c83) this.c;
        LinkedHashMap linkedHashMap = c83Var.b;
        String str = (String) this.b;
        Object obj2 = linkedHashMap.get(str);
        r1g r1gVar = (r1g) this.o;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + r1gVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        ArrayList arrayList = c83Var.d;
        arrayList.add(str);
        try {
            c83Var.b(iIntValue, r1gVar, obj);
        } catch (Exception e) {
            arrayList.remove(str);
            throw e;
        }
    }

    public void z(JSONObject jSONObject) throws NumberFormatException {
        y41 y41Var;
        m50 m50Var = (m50) this.b;
        m50Var.getClass();
        j1c j1cVar = null;
        try {
            y41 y41VarM = jSONObject.has("decorativeExternalParticipantId") ? x87.m(jSONObject) : null;
            ge1 ge1VarA = ge1.a(jSONObject.getString("participantId"));
            String strX = r1g.x(jSONObject, "decorativeParticipantId");
            if (strX != null) {
                ge1.a(strX);
            }
            j1cVar = new j1c(ge1VarA, 3, y41VarM);
        } catch (JSONException e) {
            m50Var.a.logException("ContactCallParser", "Can't parse decorative-id-changed info", e);
        }
        if (j1cVar == null || (y41Var = (y41) j1cVar.c) == null) {
            return;
        }
        pe1 pe1Var = (pe1) this.c;
        ge1 ge1Var = (ge1) j1cVar.b;
        if (pe1Var.j(ge1Var) == null) {
            return;
        }
        if (pe1Var.j(ge1Var) != null) {
            w2d w2dVarC = pe1Var.c(ge1Var);
            List listSingletonList = Collections.singletonList((ke1) pe1Var.a(new pja(ge1Var, new dr9(14), new dr9(14), new dr9(14), new dr9(14), new nfc(22, y41Var), new dr9(14)), w2dVarC).c);
            boolean zF = hhd.f(w2dVarC, pe1Var.k);
            ob1 ob1Var = pe1Var.b;
            if (zF) {
                ob1Var.a.onActiveParticipantsDeAnonimized(new nx0(listSingletonList, pe1Var.d(pe1Var.k).values()));
            }
            ob1Var.c.onCallParticipantsDeAnonimized(new se1(listSingletonList));
        }
        ((d21) this.o).onDecorativeParticipantIdChanged(new b21(ge1Var));
    }

    public /* synthetic */ jg8(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
        this.o = obj3;
    }

    public jg8(k40 k40Var) {
        this.a = 15;
        this.c = k40Var;
        ajb ajbVar = new ajb();
        this.b = ajbVar;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        this.o = new kv9(ajbVar, 50L, timeUnit, qmcVarA, false).n(de.a()).p(new sic(29, k40Var));
    }

    public jg8(String str, nm6 nm6Var) {
        this.a = 9;
        this.b = HttpPost.METHOD_NAME;
        this.c = str;
        this.o = nm6Var;
    }

    public jg8(Context context, t97 t97Var) {
        this.a = 12;
        this.c = new r7e(new nd(t97Var, context, 1));
        this.b = new r7e(new nd(t97Var, context, 2));
        this.o = new r7e(new qk8(24, this));
    }

    public jg8(r7e r7eVar) {
        this.a = 13;
        this.c = r7eVar;
        hcd hcdVarB = icd.b(0, 1, 2, 1);
        this.b = hcdVarB;
        this.o = new s0c(hcdVarB);
    }

    public jg8(i6g i6gVar) {
        this.a = 4;
        this.c = i6gVar;
    }

    public jg8(yf8 yf8Var) {
        this.a = 0;
        this.c = yf8Var;
        this.b = jg8.class.getName();
        this.o = yf8Var.a.getApplicationContext();
    }

    public jg8(b75 b75Var, z65 z65Var) {
        this.a = 8;
        this.o = b75Var;
        this.c = z65Var;
    }

    public jg8(Runnable runnable) {
        this.a = 10;
        this.b = new CopyOnWriteArrayList();
        this.o = new HashMap();
        this.c = runnable;
    }

    public jg8(fu1 fu1Var, Size size) {
        Rational rational;
        this.a = 14;
        this.c = fu1Var;
        fu1Var.b();
        fu1Var.g();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listQ = fu1Var.q(256);
            if (listQ.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listQ, new d63(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.b = rational;
        this.o = new s79(fu1Var, rational);
    }

    public jg8(String str) {
        this.a = 11;
        ul7 ul7Var = new ul7();
        this.c = ul7Var;
        this.o = ul7Var;
        this.b = str;
    }

    public jg8(m64 m64Var, String str, File file) {
        this.a = 6;
        this.o = m64Var;
        this.b = str;
        this.c = file;
    }
}
