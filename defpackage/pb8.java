package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class pb8 {
    public final /* synthetic */ int a;
    public final boolean b;
    public final List c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    public pb8(ArrayList arrayList, boolean z) {
        this.a = 0;
        this.c = arrayList == null ? Collections.emptyList() : arrayList;
        this.b = z;
    }

    public static pb8 b(Bundle bundle) {
        ArrayList arrayList = null;
        if (bundle == null) {
            return null;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                arrayList2.add(bundle2 != null ? new ta8(bundle2) : null);
            }
            arrayList = arrayList2;
        }
        return new pb8(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public CameraCaptureSession.CaptureCallback a(CameraCaptureSession.CaptureCallback captureCallback) {
        if (!this.b) {
            return captureCallback;
        }
        xq1 xq1Var = new xq1(2);
        List list = this.c;
        vn1 vn1Var = (vn1) xq1Var.b;
        list.add(vn1Var);
        vn1Var.b.c(new px4(this, xq1Var, vn1Var, 26), pa2.j());
        return new pr1(Arrays.asList(xq1Var, captureCallback));
    }

    public ch7 c() {
        List list = this.c;
        if (list.isEmpty()) {
            return as6.c;
        }
        og7 og7VarK = ct0.K(new ArrayList(list));
        sr1 sr1Var = new sr1(15);
        return ct0.A(ct0.N(og7VarK, new e3(sr1Var), pa2.j()));
    }

    public void d() {
        LinkedList linkedList = new LinkedList(this.c);
        while (!linkedList.isEmpty()) {
            ch7 ch7Var = (ch7) linkedList.poll();
            Objects.requireNonNull(ch7Var);
            ch7Var.cancel(true);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
                List list = this.c;
                sb.append(Arrays.toString(list.toArray()));
                sb.append(", isValid=");
                int size = list.size();
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= size) {
                        z = true;
                    } else {
                        ta8 ta8Var = (ta8) list.get(i);
                        if (ta8Var != null && ta8Var.d()) {
                            i++;
                        }
                    }
                }
                return hr1.j(sb, z, " }");
            default:
                return super.toString();
        }
    }

    public pb8(boolean z) {
        this.a = 1;
        this.c = Collections.synchronizedList(new ArrayList());
        this.b = z;
    }
}
