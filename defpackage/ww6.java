package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class ww6 extends fy {
    public final String X;
    public final s77 o;

    public ww6(s77 s77Var, String str, boolean z, boolean z2) {
        super(e00.INLINE_KEYBOARD, z, z2);
        this.o = s77Var;
        this.X = str;
    }

    @Override // defpackage.fy
    public final HashMap a() {
        HashMap mapA = super.a();
        ArrayList arrayList = new ArrayList();
        for (List<zt0> list : (List) this.o.a) {
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(arrayList2);
            for (zt0 zt0Var : list) {
                zt0Var.getClass();
                HashMap map = new HashMap();
                String str = zt0Var.o;
                if (str != null) {
                    map.put("url", str);
                }
                map.put("type", zt0Var.a.a);
                map.put("text", zt0Var.b);
                map.put("intent", zt0Var.c.a);
                map.put(ApiProtocol.PARAM_PAYLOAD, zt0Var.X);
                map.put("isQuick", Boolean.valueOf(zt0Var.Y));
                map.put("contactId", Long.valueOf(zt0Var.Z));
                arrayList2.add(map);
            }
        }
        mapA.put("buttons", arrayList);
        return mapA;
    }
}
