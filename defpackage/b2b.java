package defpackage;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.CameraCaptureSession;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.media3.database.DatabaseIOException;
import androidx.work.WorkRequest;
import androidx.work.impl.WorkDatabase;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import one.me.chats.picker.PickerChatController;
import org.apache.http.util.LangUtils;
import org.webrtc.CapturerObserver;
import org.webrtc.Size;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class b2b implements m7, i36, hx2, g73, ns9, zhd, h96, bw9, CapturerObserver, v2a {
    public static final String[] o = {"name", "length", "last_touch_timestamp"};
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ b2b(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public void A(long j) throws DatabaseIOException {
        c04 c04Var = (c04) this.b;
        try {
            String hexString = Long.toHexString(j);
            this.c = "ExoPlayerCacheFileMetadata" + hexString;
            if (e1f.a(c04Var.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = c04Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    e1f.b(writableDatabase, 2, hexString, 1);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.c));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.c) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public void B(a2b a2bVar) {
        aec aecVar = (aec) this.b;
        aecVar.b();
        aecVar.c();
        try {
            ((sh) this.c).C(a2bVar);
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public void C(Set set) throws DatabaseIOException {
        ((String) this.c).getClass();
        try {
            SQLiteDatabase writableDatabase = ((c04) this.b).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.c, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public void D(long j, String str, long j2) throws DatabaseIOException, SQLException {
        ((String) this.c).getClass();
        try {
            SQLiteDatabase writableDatabase = ((c04) this.b).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow((String) this.c, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public ay E() throws IOException {
        File file = (File) this.b;
        if (file.exists()) {
            File file2 = (File) this.c;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                ez3.j0("Couldn't rename file " + file + " to backup file " + file2);
            }
        }
        try {
            return new ay(file, 1);
        } catch (FileNotFoundException e) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + file, e);
            }
            try {
                return new ay(file, 1);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + file, e2);
            }
        }
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 10:
                break;
            case 19:
                sn1 sn1Var = (sn1) this.b;
                try {
                    sn1Var.b(((t26) this.c).apply(obj));
                    break;
                } catch (Throwable th) {
                    sn1Var.d(th);
                    return;
                }
            default:
                ((wx7) this.c).a(obj);
                break;
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                o73 o73Var = (o73) this.c;
                o73Var.getClass();
                Object obj = o73Var.c;
                zhd zhdVar = (zhd) this.b;
                if (obj != null) {
                    zhdVar.a(obj);
                    break;
                } else {
                    zhdVar.onError(new NullPointerException("The value supplied is null"));
                    break;
                }
            default:
                ((bw9) this.b).b();
                break;
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        ((bw9) this.b).c(obj);
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((zhd) this.b).d(xi4Var);
                break;
            case 23:
                bj4.c((AtomicReference) this.b, xi4Var);
                break;
            default:
                bj4.c((AtomicReference) this.c, xi4Var);
                break;
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        switch (this.a) {
            case 10:
                gt0.i();
                j54 j54Var = (j54) this.c;
                s4b s4bVar = (s4b) j54Var.a;
                if (((s4b) this.b) == s4bVar) {
                    int i = s4bVar.a;
                    qe4 qe4Var = (qe4) j54Var.X;
                    if (qe4Var != null) {
                        qe4Var.c = null;
                    }
                    j54Var.a = null;
                    break;
                }
                break;
            default:
                ((sn1) this.b).d(th);
                break;
        }
    }

    @Override // defpackage.v2a
    public void f() {
        ViewParent parent = ((x2a) this.c).getParent();
        ScrollView scrollView = parent instanceof ScrollView ? (ScrollView) parent : null;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }

    @Override // defpackage.ns9
    public void g(Executor executor, ls9 ls9Var) {
        synchronized (((HashMap) this.c)) {
            ai7 ai7Var = (ai7) ((HashMap) this.c).get(ls9Var);
            if (ai7Var != null) {
                ai7Var.a.set(false);
            }
            ai7 ai7Var2 = new ai7(executor, ls9Var);
            ((HashMap) this.c).put(ls9Var, ai7Var2);
            pa2.A().execute(new px4(this, ai7Var, ai7Var2, 10));
        }
    }

    @Override // defpackage.m7
    public boolean h(n7 n7Var, MenuItem menuItem) {
        return ((m7) this.b).h(n7Var, menuItem);
    }

    @Override // defpackage.m7
    public void i(n7 n7Var) {
        ((m7) this.b).i(n7Var);
        dn dnVar = (dn) this.c;
        if (dnVar.L0 != null) {
            dnVar.A0.getDecorView().removeCallbacks(dnVar.M0);
        }
        if (dnVar.K0 != null) {
            zbf zbfVar = dnVar.N0;
            if (zbfVar != null) {
                zbfVar.b();
            }
            zbf zbfVarA = eaf.a(dnVar.K0);
            zbfVarA.a(0.0f);
            dnVar.N0 = zbfVarA;
            zbfVarA.d(new tm(2, this));
        }
        dnVar.J0 = null;
        ViewGroup viewGroup = dnVar.P0;
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(viewGroup);
        dnVar.H();
    }

    @Override // defpackage.h96
    public EGLContext j(EGLDisplay eGLDisplay, int i, int[] iArr) {
        if (((EGLContext) this.c) == null) {
            this.c = ((otf) this.b).j(eGLDisplay, i, iArr);
        }
        return (EGLContext) this.c;
    }

    @Override // defpackage.m7
    public boolean k(n7 n7Var, pl8 pl8Var) {
        return ((m7) this.b).k(n7Var, pl8Var);
    }

    @Override // defpackage.h96
    public EGLSurface l(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((otf) this.b).l(eGLDisplay, obj, i, z);
    }

    @Override // defpackage.ns9
    public ch7 m() {
        return hwf.f(new hy5(8, this));
    }

    @Override // defpackage.m7
    public boolean n(n7 n7Var, Menu menu) {
        ViewGroup viewGroup = ((dn) this.c).P0;
        WeakHashMap weakHashMap = eaf.a;
        r9f.c(viewGroup);
        return ((m7) this.b).n(n7Var, menu);
    }

    @Override // defpackage.h96
    public p96 o(int i, int i2, int i3) {
        return ((otf) this.b).o(i, i2, i3);
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStarted(boolean z) {
        vka vkaVar = (vka) this.c;
        vkaVar.c.log("PatchedVideoCapturer", "onCapturerStarted");
        CapturerObserver capturerObserver = (CapturerObserver) this.b;
        if (capturerObserver != null) {
            capturerObserver.onCapturerStarted(z);
        }
        vkaVar.getClass();
    }

    @Override // org.webrtc.CapturerObserver
    public void onCapturerStopped() {
        vka vkaVar = (vka) this.c;
        vkaVar.c.log("PatchedVideoCapturer", "onCapturerStopped");
        CapturerObserver capturerObserver = (CapturerObserver) this.b;
        if (capturerObserver != null) {
            capturerObserver.onCapturerStopped();
        }
        vkaVar.getClass();
    }

    @Override // defpackage.g73, defpackage.zhd
    public void onError(Throwable th) {
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((zhd) this.b).onError(th);
                break;
            case 23:
                ((wx7) this.c).onError(th);
                break;
            default:
                ((bw9) this.b).onError(th);
                break;
        }
    }

    @Override // org.webrtc.CapturerObserver
    public void onFrameCaptured(VideoFrame videoFrame) {
        xu1 xu1Var = ((vka) this.c).b;
        xu1Var.b.a();
        xu1Var.c = new Size(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
        if (SystemClock.elapsedRealtime() - xu1Var.d >= WorkRequest.MIN_BACKOFF_MILLIS) {
            xu1Var.a.log("CameraStatCollector", xu1Var.toString());
            xu1Var.d = SystemClock.elapsedRealtime();
        }
        if (((CapturerObserver) this.b) == null) {
            return;
        }
        VideoSink videoSink = ((vka) this.c).Y;
        ((vka) this.c).getClass();
        if (p0e.M(Build.MANUFACTURER, "xiaomi", true) || !(videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer)) {
            if (videoSink != null) {
                videoSink.onFrame(videoFrame);
            }
            ((CapturerObserver) this.b).onFrameCaptured(videoFrame);
        } else {
            VideoFrame videoFrame2 = new VideoFrame(new pfc((VideoFrame.TextureBuffer) videoFrame.getBuffer(), videoFrame.getRotation(), ((vka) this.c).X.getHandler(), ((vka) this.c).o), 0, videoFrame.getTimestampNs());
            if (videoSink != null) {
                videoSink.onFrame(videoFrame2);
            }
            ((CapturerObserver) this.b).onFrameCaptured(videoFrame2);
        }
    }

    @Override // defpackage.h96
    public EGLSurface p(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        ((otf) this.b).getClass();
        return gt0.m(eGLContext, eGLDisplay);
    }

    @Override // defpackage.v2a
    public void q(long j) {
        k77[] k77VarArr = PickerChatController.F0;
        ((PickerChatController) this.b).o0().r(j);
    }

    @Override // defpackage.ns9
    public void r(ls9 ls9Var) {
        synchronized (((HashMap) this.c)) {
            try {
                ai7 ai7Var = (ai7) ((HashMap) this.c).remove(ls9Var);
                if (ai7Var != null) {
                    ai7Var.a.set(false);
                    pa2.A().execute(new zo5(this, 11, ai7Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public cu3 s() {
        return new cu3(this);
    }

    public boolean t(int i) {
        return ((wi5) this.b).a.get(i);
    }

    public byte[] u(w05 w05Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        try {
            dataOutputStream.writeBytes(w05Var.a);
            dataOutputStream.writeByte(0);
            String str = w05Var.b;
            if (str == null) {
                str = "";
            }
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(w05Var.c);
            dataOutputStream.writeLong(w05Var.o);
            dataOutputStream.write(w05Var.X);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // defpackage.h96
    public void v(EGLDisplay eGLDisplay) {
    }

    public CctBackendFactory w(String str) {
        Map mapEmptyMap;
        PackageManager packageManager;
        ServiceInfo serviceInfo;
        if (((Map) this.c) == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            Bundle bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
            if (bundle == null) {
                mapEmptyMap = Collections.emptyMap();
            } else {
                HashMap map = new HashMap();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && str2.startsWith("backend:")) {
                        for (String str3 : ((String) obj).split(",", -1)) {
                            String strTrim = str3.trim();
                            if (!strTrim.isEmpty()) {
                                map.put(strTrim, str2.substring(8));
                            }
                        }
                    }
                }
                mapEmptyMap = map;
            }
            this.c = mapEmptyMap;
        }
        String str4 = (String) ((Map) this.c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    public HashMap x() throws DatabaseIOException {
        try {
            ((String) this.c).getClass();
            Cursor cursorQuery = ((c04) this.b).getReadableDatabase().query((String) this.c, o, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new lv0(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public e75 y(Object... objArr) {
        Constructor constructorA;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    constructorA = ((i74) this.b).a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructorA = null;
        }
        if (constructorA == null) {
            return null;
        }
        try {
            return (e75) constructorA.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    public Long z(String str) {
        pec pecVarA = pec.a(1, "SELECT long_value FROM Preference where `key`=?");
        pecVarA.f(1, str);
        aec aecVar = (aec) this.b;
        aecVar.b();
        Long lValueOf = null;
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            if (cursorO.moveToFirst() && !cursorO.isNull(0)) {
                lValueOf = Long.valueOf(cursorO.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public /* synthetic */ b2b(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ b2b(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public b2b(int i) {
        this.a = i;
        switch (i) {
            case 13:
                this.b = new LinkedHashMap();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case 22:
                this.b = new vb9();
                this.c = new HashMap();
                break;
            case 26:
                this.b = new otf(14);
                break;
            default:
                this.b = new AtomicReference(Float.valueOf(0.0f));
                this.c = new AtomicBoolean(false);
                break;
        }
    }

    public b2b(yha yhaVar) {
        this.a = 8;
        t97 t97Var = mqc.t;
        this.b = yhaVar;
        this.c = t97Var;
    }

    public b2b(mn mnVar) {
        this.a = 21;
        this.b = (HashMap) mnVar.b;
        this.c = (ArrayList) mnVar.c;
    }

    public b2b(WorkDatabase workDatabase) {
        this.a = 0;
        this.b = workDatabase;
        this.c = new sh(workDatabase, 16);
    }

    public b2b(CameraCaptureSession cameraCaptureSession, h2g h2gVar) {
        this.a = 9;
        cameraCaptureSession.getClass();
        this.b = cameraCaptureSession;
        this.c = h2gVar;
    }

    public b2b(File file) {
        this.a = 4;
        this.b = file;
        this.c = new File(file.getPath() + ".bak");
    }

    public b2b(Context context) {
        this.a = 25;
        this.c = null;
        this.b = context;
    }

    public b2b(bm0 bm0Var) {
        this.a = 5;
        this.c = bm0Var;
    }

    public b2b(wi5 wi5Var, SparseArray sparseArray) {
        this.a = 2;
        this.b = wi5Var;
        SparseBooleanArray sparseBooleanArray = wi5Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int iB = wi5Var.b(i);
            gd gdVar = (gd) sparseArray.get(iB);
            gdVar.getClass();
            sparseArray2.append(iB, gdVar);
        }
        this.c = sparseArray2;
    }

    public b2b(sn1 sn1Var) {
        this.a = 19;
        o36 o36Var = ct0.b;
        this.b = sn1Var;
        this.c = o36Var;
    }

    public b2b(ArrayList arrayList, ArrayList arrayList2) {
        this.a = 20;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public b2b(int i, int i2) {
        this.a = 20;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public b2b(int i, int i2, int i3) {
        this.a = 20;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public b2b(i74 i74Var) {
        this.a = 15;
        this.b = i74Var;
        this.c = new AtomicBoolean(false);
    }

    public b2b(o48 o48Var, Looper looper) {
        this.a = 24;
        this.c = o48Var;
        this.b = new Handler(looper, new fi4(4, this));
    }
}
