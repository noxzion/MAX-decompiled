package defpackage;

import android.os.Bundle;
import androidx.fragment.app.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class x73 implements jx9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e83 b;

    public /* synthetic */ x73(b bVar, int i) {
        this.a = i;
        this.b = bVar;
    }

    @Override // defpackage.jx9
    public final void a() {
        switch (this.a) {
            case 0:
                e83 e83Var = this.b;
                Bundle bundleC = ((mm) e83Var.o.o).c("android:support:activity-result");
                if (bundleC != null) {
                    c83 c83Var = e83Var.w0;
                    c83Var.getClass();
                    ArrayList<Integer> integerArrayList = bundleC.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleC.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            c83Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle = bundleC.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = c83Var.g;
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            LinkedHashMap linkedHashMap = c83Var.b;
                            boolean zContainsKey = linkedHashMap.containsKey(str);
                            LinkedHashMap linkedHashMap2 = c83Var.a;
                            if (zContainsKey) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    ete.f(linkedHashMap2);
                                    linkedHashMap2.remove(num);
                                }
                            }
                            int iIntValue = integerArrayList.get(i).intValue();
                            String str2 = stringArrayList.get(i);
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str2);
                            linkedHashMap.put(str2, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                hx5 hx5Var = (hx5) ((b) this.b).I0.b;
                hx5Var.D0.b(hx5Var, hx5Var, null);
                break;
        }
    }
}
