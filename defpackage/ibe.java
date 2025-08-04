package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.XmlResourceParser;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraEnumerator;
import org.webrtc.CameraVideoCapturer;

/* loaded from: classes2.dex */
public abstract class ibe implements CameraEnumerator {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public static float J(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public abstract IntentFilter A();

    public void B(RecyclerView recyclerView) {
        f6c f6cVar = (f6c) this.c;
        if (f6cVar == null && ((h6c) this.b) == null) {
            return;
        }
        if (f6cVar != null && recyclerView.getAdapter() != ((f6c) this.c)) {
            udd.S(getClass().getName(), "adapter was changed! cached adapter = " + ((f6c) this.c) + ", recyclerView.adapter = " + recyclerView.getAdapter(), new IllegalStateException("adapter was changed"));
        }
        f6c f6cVar2 = (f6c) this.c;
        h6c h6cVar = (h6c) this.b;
        if (f6cVar2 != null && h6cVar != null) {
            f6cVar2.B(h6cVar);
        }
        this.c = null;
        this.b = null;
    }

    public Object C(Context context, XmlResourceParser xmlResourceParser) {
        Integer num = (Integer) at7.b(xmlResourceParser).get(((vg) this.b).a);
        return num != null ? z(context, xmlResourceParser, num.intValue()) : this.c;
    }

    public abstract int D();

    public abstract CameraCharacteristics E(String str);

    public ArrayList F() {
        ArrayList arrayList = new ArrayList();
        for (String str : getDeviceNames()) {
            List<CameraEnumerationAndroid.CaptureFormat> supportedFormats = H().getSupportedFormats(str);
            arrayList.add(isFrontFacing(str) ? new bu1(str, supportedFormats) : isBackFacing(str) ? new au1(str, supportedFormats) : new cu1(str, supportedFormats));
        }
        return arrayList;
    }

    public Set G() {
        return Collections.emptySet();
    }

    public abstract CameraEnumerator H();

    public du1 I(int i) {
        ArrayList arrayListF = F();
        int i2 = ug0.$EnumSwitchMapping$0[hr1.t(i)];
        Object obj = null;
        if (i2 == 1) {
            Iterator it = arrayListF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((du1) next) instanceof bu1) {
                    obj = next;
                    break;
                }
            }
            return (du1) obj;
        }
        if (i2 == 2) {
            Iterator it2 = arrayListF.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((du1) next2) instanceof au1) {
                    obj = next2;
                    break;
                }
            }
            return (du1) obj;
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator it3 = arrayListF.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (((du1) next3) instanceof cu1) {
                obj = next3;
                break;
            }
        }
        return (du1) obj;
    }

    public int K() {
        if (((t97) this.c).a()) {
            return Q().getMeasuredHeight();
        }
        return 0;
    }

    public int L() {
        if (((t97) this.c).a()) {
            return Q().getMeasuredWidth();
        }
        return 0;
    }

    public MenuItem M(MenuItem menuItem) {
        if (!(menuItem instanceof b4e)) {
            return menuItem;
        }
        b4e b4eVar = (b4e) menuItem;
        if (((kgd) this.c) == null) {
            this.c = new kgd();
        }
        MenuItem menuItem2 = (MenuItem) ((kgd) this.c).get(b4eVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        yl8 yl8Var = new yl8((Context) this.b, b4eVar);
        ((kgd) this.c).put(b4eVar, yl8Var);
        return yl8Var;
    }

    public short N() {
        return ((dfa) this.c).a;
    }

    public int O() {
        return ((HashMap) this.b).hashCode();
    }

    public jbe P() {
        return jbe.b0;
    }

    public View Q() {
        return (View) ((t97) this.c).getValue();
    }

    public View R() {
        if (((t97) this.c).a()) {
            return Q();
        }
        return null;
    }

    public abstract void S();

    public void T(int i, int i2) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            n1g.D(Q(), i, i2, 0, 12);
        }
    }

    public void U(int i, int i2) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            ((View) t97Var.getValue()).measure(i, i2);
        }
    }

    public boolean V() {
        return !(this instanceof w60);
    }

    public abstract h6c W(RecyclerView recyclerView, f6c f6cVar);

    public abstract void X();

    public void Y(View view) {
    }

    public abstract void Z(String str, Executor executor, CameraDevice.StateCallback stateCallback);

    public abstract void a0(mi0 mi0Var);

    public abstract void b0(ryc rycVar, fr1 fr1Var);

    public abstract void c0();

    @Override // org.webrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraVideoCapturer.CaptureFormatHelper captureFormatHelper) {
        try {
            return H().createCapturer(str, cameraEventsHandler, captureFormatHelper);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "camera error";
            }
            ((xwb) this.b).reportException((String) this.c, message, e);
            return null;
        }
    }

    public void d(String str, boolean z) {
        ((HashMap) this.b).put(str, Boolean.valueOf(z));
    }

    public void d0() {
        y();
        IntentFilter intentFilterA = A();
        if (intentFilterA.countActions() == 0) {
            return;
        }
        if (((an) this.b) == null) {
            this.b = new an(0, this);
        }
        ((dn) this.c).z0.registerReceiver((an) this.b, intentFilterA);
    }

    public abstract void e0();

    public abstract void f0();

    public void g(int i, String str) {
        ((HashMap) this.b).put(str, Integer.valueOf(i));
    }

    public abstract void g0(CameraManager.AvailabilityCallback availabilityCallback);

    @Override // org.webrtc.CameraEnumerator
    public String[] getDeviceNames() {
        return H().getDeviceNames();
    }

    @Override // org.webrtc.CameraEnumerator
    public List getSupportedFormats(String str) {
        return H().getSupportedFormats(str);
    }

    public void h(String str, List list) {
        ((HashMap) this.b).put(str, list);
    }

    public void i(String str, long[] jArr) {
        ((HashMap) this.b).put(str, jArr);
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isBackFacing(String str) {
        return H().isBackFacing(str);
    }

    @Override // org.webrtc.CameraEnumerator
    public boolean isFrontFacing(String str) {
        return H().isFrontFacing(str);
    }

    public void n(long j, String str) {
        ((HashMap) this.b).put(str, Long.valueOf(j));
    }

    public void p(String str, Map map) {
        ((HashMap) this.b).put(str, map);
    }

    public void s(String str, String str2) {
        ((HashMap) this.b).put(str, str2);
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ete.S((HashMap) this.b);
            default:
                return super.toString();
        }
    }

    public void u() {
        ViewGroup viewGroup = (ViewGroup) this.b;
        if (viewGroup == null) {
            viewGroup = null;
        }
        jjd.e(viewGroup, Q(), new ViewGroup.LayoutParams(-2, -2));
        Q().setVisibility(0);
    }

    public void v(RecyclerView recyclerView) {
        B(recyclerView);
        f6c adapter = recyclerView.getAdapter();
        if (adapter == null) {
            throw new IllegalArgumentException("require not null adapter".toString());
        }
        this.c = adapter;
        h6c h6cVarW = W(recyclerView, adapter);
        this.b = h6cVarW;
        adapter.z(h6cVarW);
    }

    public boolean w() {
        return this instanceof l99;
    }

    public abstract void x();

    public void y() {
        an anVar = (an) this.b;
        if (anVar != null) {
            try {
                ((dn) this.c).z0.unregisterReceiver(anVar);
            } catch (IllegalArgumentException unused) {
            }
            this.b = null;
        }
    }

    public abstract Object z(Context context, XmlResourceParser xmlResourceParser, int i);

    public /* synthetic */ ibe(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public ibe(xwb xwbVar) {
        this.a = 4;
        this.b = xwbVar;
        this.c = getClass().getSimpleName();
    }

    @Override // org.webrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        try {
            return H().createCapturer(str, cameraEventsHandler);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "camera error";
            }
            ((xwb) this.b).reportException((String) this.c, message, e);
            return null;
        }
    }

    public ibe(u16 u16Var) {
        this.a = 6;
        this.c = ez3.O(3, new x2(u16Var, 4, this));
    }

    public ibe(dfa dfaVar) {
        this.a = 0;
        this.b = new HashMap();
        this.c = dfaVar;
    }

    public ibe(Context context) {
        this.a = 5;
        this.b = context;
    }

    public ibe(int i) {
        this.a = 9;
        this.c = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            ((ArrayList) this.c).add(new pn4());
        }
    }

    public ibe(CameraDevice cameraDevice, d8 d8Var) {
        this.a = 7;
        cameraDevice.getClass();
        this.b = cameraDevice;
        this.c = d8Var;
    }

    public ibe(Context context, gp0 gp0Var) {
        this.a = 8;
        this.b = (CameraManager) context.getSystemService("camera");
        this.c = gp0Var;
    }

    public ibe(dn dnVar) {
        this.a = 2;
        this.c = dnVar;
    }
}
