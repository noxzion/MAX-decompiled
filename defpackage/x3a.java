package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioAttributes;
import android.os.Process;
import android.util.Size;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.utils.ImageUtil$CodecFailedException;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;

/* loaded from: classes.dex */
public final class x3a implements p0c, o51, b11, i36, sj4, Provider, iba, m9f, cj7, wq6 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ x3a(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static x3a D(int i, int i2, int i3) {
        return new x3a(1, AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, false, i3));
    }

    public static ea0 G(p90 p90Var) throws ImageCaptureException {
        ea0 ea0Var = p90Var.a;
        lr6 lr6Var = (lr6) ea0Var.a;
        Rect rect = ea0Var.e;
        try {
            byte[] bArrI = am7.I(lr6Var, rect, p90Var.b, ea0Var.f);
            try {
                i25 i25Var = new i25(new v25(new ByteArrayInputStream(bArrI)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                RectF rectF = hqe.a;
                Matrix matrix = new Matrix(ea0Var.g);
                matrix.postTranslate(-rect.left, -rect.top);
                return new ea0(bArrI, i25Var, 256, size, rect2, ea0Var.f, matrix, ea0Var.h);
            } catch (IOException e) {
                throw new ImageCaptureException("Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (ImageUtil$CodecFailedException e2) {
            throw new ImageCaptureException("Failed to encode the image to JPEG.", e2);
        }
    }

    public boolean A() {
        lb8 lb8Var = (lb8) this.b;
        return lb8Var != null && lb8Var.d;
    }

    public boolean B(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        if (linkedHashMap.containsKey(str)) {
            return ((nye) linkedHashMap.get(str)).e;
        }
        return false;
    }

    public void C() {
        ((hx5) this.b).D0.S();
    }

    public void E(Rect rect, View view, RecyclerView recyclerView) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int iR = RecyclerView.R(view);
        SparseArray sparseArray = (SparseArray) this.b;
        if (iR == -1) {
            sparseArray.remove(iR);
            return;
        }
        int[] iArr = (int[]) sparseArray.get(iR);
        if (iArr == null) {
            iArr = new int[8];
            sparseArray.put(iR, iArr);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i = (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0) + ((n6c) view.getLayoutParams()).b.left;
        iArr[1] = i;
        iArr[0] = i + rect.left;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i2 = (marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0) + ((n6c) view.getLayoutParams()).b.top;
        iArr[3] = i2;
        iArr[2] = i2 + rect.top;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i3 = (marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0) + ((n6c) view.getLayoutParams()).b.right;
        iArr[5] = i3;
        iArr[4] = i3 + rect.right;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        int i4 = (marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0) + ((n6c) view.getLayoutParams()).b.bottom;
        iArr[7] = i4;
        iArr[6] = i4 + rect.bottom;
    }

    public ea0 F(p90 p90Var, int i) {
        byte[] bArrCopyOfRange;
        byte b;
        ea0 ea0Var = p90Var.a;
        lr6 lr6Var = (lr6) ea0Var.a;
        int i2 = 0;
        if (((IncorrectJpegMetadataQuirk) ((lhd) this.b).b) == null) {
            ByteBuffer byteBufferE = lr6Var.v()[0].E();
            bArrCopyOfRange = new byte[byteBufferE.capacity()];
            byteBufferE.rewind();
            byteBufferE.get(bArrCopyOfRange);
        } else {
            ByteBuffer byteBufferE2 = lr6Var.v()[0].E();
            int iCapacity = byteBufferE2.capacity();
            byte[] bArr = new byte[iCapacity];
            byteBufferE2.rewind();
            byteBufferE2.get(bArr);
            int i3 = 2;
            for (int i4 = 2; i4 + 4 <= iCapacity && (b = bArr[i4]) == -1; i4 += (((bArr[i4 + 2] & 255) << 8) | (bArr[i4 + 3] & 255)) + 2) {
                if (b == -1 && bArr[i4 + 1] == -38) {
                    break;
                }
            }
            while (true) {
                int i5 = i3 + 1;
                if (i5 > iCapacity) {
                    i2 = -1;
                    break;
                }
                if (bArr[i3] == -1 && bArr[i5] == -40) {
                    i2 = i3;
                    break;
                }
                i3 = i5;
            }
            bArrCopyOfRange = i2 != -1 ? Arrays.copyOfRange(bArr, i2, byteBufferE2.limit()) : bArr;
        }
        byte[] bArr2 = bArrCopyOfRange;
        i25 i25Var = ea0Var.b;
        Objects.requireNonNull(i25Var);
        return new ea0(bArr2, i25Var, i, ea0Var.d, ea0Var.e, ea0Var.f, ea0Var.g, ea0Var.h);
    }

    public void H(Object obj, String str) {
        HashMap map = (HashMap) this.b;
        if (obj == null) {
            map.put(str, null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            map.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            boolean[] zArr = (boolean[]) obj;
            zy3 zy3Var = zy3.b;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            map.put(str, boolArr);
            return;
        }
        if (cls == byte[].class) {
            byte[] bArr = (byte[]) obj;
            zy3 zy3Var2 = zy3.b;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            map.put(str, bArr2);
            return;
        }
        if (cls == int[].class) {
            int[] iArr = (int[]) obj;
            zy3 zy3Var3 = zy3.b;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            map.put(str, numArr);
            return;
        }
        if (cls == long[].class) {
            long[] jArr = (long[]) obj;
            zy3 zy3Var4 = zy3.b;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            map.put(str, lArr);
            return;
        }
        if (cls == float[].class) {
            float[] fArr = (float[]) obj;
            zy3 zy3Var5 = zy3.b;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            map.put(str, fArr2);
            return;
        }
        if (cls != double[].class) {
            throw new IllegalArgumentException("Key " + str + "has invalid type " + cls);
        }
        double[] dArr = (double[]) obj;
        zy3 zy3Var6 = zy3.b;
        Double[] dArr2 = new Double[dArr.length];
        while (i < dArr.length) {
            dArr2[i] = Double.valueOf(dArr[i]);
            i++;
        }
        map.put(str, dArr2);
    }

    public void I(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            H(entry.getValue(), (String) entry.getKey());
        }
    }

    @Override // defpackage.iba
    public void J(jba jbaVar) {
        ((web) ((cfb) this.b)).b.invoke(jbaVar);
    }

    public void K(String str, boolean z) {
        ((HashMap) this.b).put(str, Boolean.valueOf(z));
    }

    public void L(long j, String str) {
        ((HashMap) this.b).put(str, Long.valueOf(j));
    }

    public void M(String str, String str2) {
        ((HashMap) this.b).put(str, str2);
    }

    public void N(String str, c2d c2dVar, pye pyeVar, va0 va0Var, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        if (linkedHashMap.containsKey(str)) {
            nye nyeVar = new nye(c2dVar, pyeVar, va0Var, list);
            nye nyeVar2 = (nye) linkedHashMap.get(str);
            nyeVar.e = nyeVar2.e;
            nyeVar.f = nyeVar2.f;
            linkedHashMap.put(str, nyeVar);
        }
    }

    @Override // defpackage.n0c
    public /* bridge */ /* synthetic */ Object T0(Object obj, k77 k77Var) {
        return z(k77Var);
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        cp5 cp5Var = (cp5) obj;
        if (cp5Var == null) {
            return;
        }
        ((st1) this.b).w.i(Integer.valueOf(cp5Var.a ? 2 : 3));
    }

    @Override // defpackage.sj4
    public void b() {
        ygd ygdVar = (ygd) ((vj4) this.b).e;
        ygdVar.getClass();
        k77[] k77VarArr = VideoViewerWidget.y0;
        i9f i9fVarN0 = ((VideoViewerWidget) ygdVar.a).n0();
        if (i9fVarN0 != null) {
            ((ChatMediaViewerScreen) i9fVarN0).E0(true);
        }
    }

    @Override // defpackage.sj4
    public void c(int i) {
        vj4.a((vj4) this.b, true, i * 10);
    }

    @Override // defpackage.m9f
    public int d(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        ((a) this.b).getClass();
        return a.F(view) - ((ViewGroup.MarginLayoutParams) n6cVar).topMargin;
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        if (th instanceof CameraControl$OperationCanceledException) {
            return;
        }
        ((st1) this.b).w.i(4);
    }

    @Override // defpackage.wq6
    public void f() {
        ssd ssdVar = (ssd) this.b;
        ssdVar.b(ssdVar.f, new Exception("onDownloadFailed"));
    }

    @Override // defpackage.cj7
    public void g(fj7 fj7Var, long j, long j2, boolean z) {
    }

    @Override // javax.inject.Provider
    public Object get() {
        String packageName = ((Context) ((Provider) this.b).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.o51
    public int h() {
        ViewPager2 viewPager2 = ((r51) this.b).N0;
        int measuredHeight = viewPager2.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i = measuredHeight - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
        ViewGroup.LayoutParams layoutParams2 = viewPager2.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        return i - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
    }

    @Override // defpackage.m9f
    public int i() {
        return ((a) this.b).L();
    }

    public Object j(Object obj) throws Exception {
        ea0 ea0VarG;
        p90 p90Var = (p90) obj;
        ea0 ea0Var = p90Var.a;
        try {
            int i = ea0Var.c;
            Object obj2 = ea0Var.a;
            if (i == 35) {
                ea0VarG = G(p90Var);
            } else {
                if (i != 256 && i != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + i);
                }
                ea0VarG = F(p90Var, i);
            }
            ((lr6) obj2).close();
            return ea0VarG;
        } catch (Throwable th) {
            ((lr6) ea0Var.a).close();
            throw th;
        }
    }

    public zy3 k() {
        zy3 zy3Var = new zy3((HashMap) this.b);
        zy3.f(zy3Var);
        return zy3Var;
    }

    @Override // defpackage.m9f
    public int l() {
        a aVar = (a) this.b;
        return aVar.o - aVar.I();
    }

    @Override // defpackage.m9f
    public View m(int i) {
        return ((a) this.b).v(i);
    }

    @Override // defpackage.m9f
    public int n(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        ((a) this.b).getClass();
        return a.z(view) + ((ViewGroup.MarginLayoutParams) n6cVar).bottomMargin;
    }

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        udd.q(x3a.class.getName(), "set new router");
        this.b = (ygc) obj2;
    }

    @Override // defpackage.wq6
    public void p(String str) {
        ssd ssdVar = (ssd) this.b;
        ssdVar.c(ssdVar.f, new File(str));
    }

    @Override // defpackage.cj7
    public void q(fj7 fj7Var, long j, long j2) {
        boolean z;
        mod modVar = (mod) this.b;
        if (modVar != null) {
            synchronized (bm3.X) {
                z = bm3.Y;
            }
            if (z) {
                modVar.G();
                return;
            }
            IOException iOException = new IOException(new ConcurrentModificationException());
            ty3 ty3Var = (ty3) modVar.b;
            ty3Var.getClass();
            oyb.b("Failed to resolve time offset.", iOException);
            ty3Var.s(true);
        }
    }

    public ue r(stf stfVar, Rect rect) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.b;
        if (animatedFactoryV2Impl.g == null) {
            animatedFactoryV2Impl.g = new qr4(6);
        }
        return new ue(animatedFactoryV2Impl.g, stfVar, rect, animatedFactoryV2Impl.d);
    }

    public b2d s() {
        b2d b2dVar = new b2d();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            nye nyeVar = (nye) entry.getValue();
            if (nyeVar.e) {
                b2dVar.a(nyeVar.a);
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.toString();
        return b2dVar;
    }

    public Collection t() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            if (((nye) entry.getValue()).e) {
                arrayList.add(((nye) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public String toString() {
        switch (this.a) {
            case 26:
                return rf0.f(((long[]) this.b).length, "Subject{organizationIds=", "}");
            case 27:
            default:
                return super.toString();
            case 28:
                return "TracerFeature::" + ((String) this.b);
        }
    }

    public Collection u() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.b).entrySet()) {
            if (((nye) entry.getValue()).e) {
                arrayList.add(((nye) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public File v() {
        mg5 mg5Var = (mg5) ((w4) this.b).c(mg5.class);
        mg5Var.getClass();
        return mg5.g(mg5Var.b(), "stickerCache");
    }

    public void w(Rect rect, View view, int i) {
        int[] iArr = (int[]) ((SparseArray) this.b).get(i, null);
        if (iArr == null) {
            return;
        }
        rect.set(view.getLeft() - iArr[0], view.getTop() - iArr[2], view.getRight() + iArr[4], view.getBottom() + iArr[6]);
    }

    public void x(Rect rect, View view, int i) {
        int[] iArr = (int[]) ((SparseArray) this.b).get(i, null);
        if (iArr == null) {
            return;
        }
        rect.set(view.getLeft() - iArr[0], view.getTop() - iArr[2], view.getRight() + iArr[4], view.getTop() - iArr[3]);
    }

    @Override // defpackage.cj7
    public sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        mod modVar = (mod) this.b;
        if (modVar != null) {
            ty3 ty3Var = (ty3) modVar.b;
            ty3Var.getClass();
            oyb.b("Failed to resolve time offset.", iOException);
            ty3Var.s(true);
        }
        return jj7.X;
    }

    public ygc z(k77 k77Var) {
        ygc ygcVar = (ygc) this.b;
        if (ygcVar != null) {
            return ygcVar;
        }
        throw new IllegalStateException(("Property " + k77Var.getName() + " should be initialized before get.").toString());
    }

    public /* synthetic */ x3a(int i, boolean z) {
        this.a = i;
    }

    public x3a(k20 k20Var) {
        this.a = 3;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(k20Var.a).setFlags(k20Var.b).setUsage(k20Var.c);
        int i = oze.a;
        if (i >= 29) {
            g20.a(usage, k20Var.d);
        }
        if (i >= 32) {
            i20.a(usage, k20Var.e);
        }
        this.b = usage.build();
    }

    public x3a(String str) {
        this.a = 29;
        this.b = new LinkedHashMap();
    }

    public x3a(xe6 xe6Var) {
        this.a = 15;
        this.b = new lhd(xe6Var);
    }

    public x3a(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = 14;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public x3a(Context context) {
        this.a = 4;
        this.b = context.getApplicationContext();
    }

    public x3a(pa3 pa3Var) {
        this.a = 27;
        this.b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), pa3Var);
    }

    public x3a(int i) {
        this.a = i;
        switch (i) {
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                this.b = new SparseArray();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                Process.getStartElapsedRealtime();
                this.b = new lr();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }
}
