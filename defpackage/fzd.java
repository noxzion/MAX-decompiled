package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

/* loaded from: classes.dex */
public final class fzd implements of3 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ fzd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public uaf a(xy2 xy2Var) {
        String str;
        Class cls = xy2Var.a;
        String canonicalName = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map = xy2.c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        if (canonicalName != null) {
            return ((w4g) this.b).u(xy2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        ke1 ke1Var;
        ge1 ge1Var;
        switch (this.a) {
            case 2:
                ((UploadFileAttachWorker) this.b).e((Throwable) obj);
                break;
            default:
                pd pdVar = (pd) this.b;
                if (pdVar.a) {
                    ((xwb) pdVar.b).log("OwnTalkingReporter", "on voice stop detected and reported");
                    rgc rgcVar = (rgc) pdVar.Y;
                    if (rgcVar != null) {
                        pe1 pe1Var = (pe1) rgcVar.b;
                        ke1 ke1Var2 = pe1Var.a;
                        boolean zD = ke1Var2.d();
                        ke1Var2.n = false;
                        if (zD != ke1Var2.d() && (ge1Var = (ke1Var = pe1Var.a).a) != null) {
                            pe1Var.e(pe1Var.c(ge1Var), Collections.singletonList(ke1Var));
                        }
                    }
                    pdVar.a = false;
                    break;
                }
                break;
        }
    }

    public void b(v2b v2bVar) {
        yha yhaVar = (yha) this.b;
        yhaVar.a = v2bVar;
        Iterator it = ((LinkedList) yhaVar.c).iterator();
        while (it.hasNext()) {
            ((h0g) it.next()).b();
        }
        ((LinkedList) yhaVar.c).clear();
        yhaVar.b = null;
    }

    public fzd(Context context, String str) {
        this.a = 1;
        this.b = new r7e(new pxa(context, 4, str));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fzd(bbf bbfVar, zaf zafVar) {
        this(bbfVar, zafVar, fw3.b);
        this.a = 3;
    }

    public fzd(bbf bbfVar, zaf zafVar, hw3 hw3Var) {
        this.a = 3;
        this.b = new w4g(bbfVar, zafVar, hw3Var, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fzd(cbf cbfVar) {
        zaf zafVarN;
        hw3 hw3VarO;
        this.a = 3;
        bbf bbfVarV = cbfVar.v();
        boolean z = cbfVar instanceof le6;
        if (z) {
            zafVarN = ((le6) cbfVar).n();
        } else {
            zafVarN = sc4.a;
        }
        if (z) {
            hw3VarO = ((le6) cbfVar).o();
        } else {
            hw3VarO = fw3.b;
        }
        this(bbfVarV, zafVarN, hw3VarO);
    }
}
