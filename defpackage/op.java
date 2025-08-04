package defpackage;

import java.util.Collections;
import java.util.Map;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class op extends pv3 implements c6a {
    public static final op a = new op();
    public static t97 b;
    public static final String[] c;
    public static final r7e d;
    public static final r7e e;

    static {
        bv2.m.getClass();
        c = new String[]{"Prefs", "FilePrefs", av2.b, "chats-list-job-executor"};
        d = new r7e(new m(7));
        e = new r7e(new m(8));
    }

    @Override // defpackage.pv3
    public final void a(String str, Throwable th) {
        t97 t97Var;
        yzc yzcVar;
        r7e r7eVar = e;
        if (str != null && str.length() != 0) {
            if (((sne) r7eVar.getValue()) != null) {
                sne.b(null, th, str);
            }
        } else if (((th instanceof Error) || !((t97Var = b) == null || (yzcVar = (yzc) t97Var.getValue()) == null || !yzcVar.m(PmsKey.f116tracernonfatalcrashedenabled, false))) && ((sne) r7eVar.getValue()) != null) {
            sne.b(null, th, null);
        }
    }

    @Override // defpackage.pv3
    public final void b(String str, String str2) {
        if (((nne) d.getValue()) != null) {
            nne nneVar = nne.a;
            Map mapSingletonMap = Collections.singletonMap(str, str2);
            if (nne.b) {
                return;
            }
            try {
                i3d i3dVar = nne.e;
                if (i3dVar == null) {
                    i3dVar = null;
                }
                i3dVar.f(mapSingletonMap);
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.pv3
    public final void c(String str) {
        if (((nne) d.getValue()) != null) {
            try {
                i3d i3dVar = nne.e;
                if (i3dVar == null) {
                    i3dVar = null;
                }
                i3dVar.getClass();
                i3dVar.f(Collections.singletonMap("userId", str));
            } catch (Exception unused) {
            }
        }
    }
}
