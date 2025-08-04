package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.webrtc.RTCStats;
import org.webrtc.RTCStatsReport;

/* loaded from: classes.dex */
public final class d4b implements i36, p60, zhd, g1e, jtc, hcf, cr3 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public /* synthetic */ d4b(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public static w4g i(RTCStats rTCStats, RTCStatsReport rTCStatsReport) {
        String strSubstring;
        String str;
        k77[] k77VarArr = bxb.a;
        RTCStats rTCStats2 = rTCStatsReport.getStatsMap().get(rTCStats.getMembers().get("codecId"));
        String str2 = "";
        if (rTCStats2 != null && (strSubstring = (String) bxb.b.T0(rTCStats2, bxb.a[0])) != null) {
            int iV = h0e.V(strSubstring);
            while (true) {
                if (-1 < iV) {
                    if (strSubstring.charAt(iV) == '/') {
                        strSubstring = strSubstring.substring(iV + 1);
                        break;
                    }
                    iV--;
                } else {
                    break;
                }
            }
        } else {
            strSubstring = "";
        }
        q52 q52Var = bxb.d;
        k77[] k77VarArr2 = bxb.a;
        String str3 = (String) q52Var.T0(rTCStats, k77VarArr2[2]);
        if (str3 == null && (str3 = (String) bxb.c.T0(rTCStats, k77VarArr2[1])) == null) {
            str3 = "";
        }
        if (rTCStats2 != null && (str = (String) bxb.e.T0(rTCStats2, k77VarArr2[3])) != null) {
            str2 = str;
        }
        if (rTCStats2 != null) {
        }
        return new w4g(strSubstring, str3, str2, 14);
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 0:
                ((sn1) this.b).b((hv1) this.c);
                break;
            case 3:
                ((zhd) this.c).a(obj);
                break;
            case 6:
                zhd zhdVar = (zhd) this.b;
                try {
                    ((lk0) ((o73) this.c).c).accept(obj, null);
                    zhdVar.a(obj);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    zhdVar.onError(th);
                    return;
                }
            default:
                ((rf3) this.b).accept(new bb0(0, (Surface) this.c));
                break;
        }
    }

    @Override // defpackage.jtc
    public void b(bke bkeVar, h75 h75Var, pse pseVar) {
    }

    @Override // defpackage.hcf
    public int c(int i) {
        return i;
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        switch (this.a) {
            case 3:
                bj4.c((AtomicReference) this.b, xi4Var);
                break;
            default:
                ((zhd) this.b).d(xi4Var);
                break;
        }
    }

    @Override // defpackage.hcf
    public void dispose() {
        SparseArray sparseArray = (SparseArray) ((k2e) this.c).a;
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            List list = (List) sparseArray.valueAt(size);
            if (list.remove((zg9) this.b) && list.isEmpty()) {
                sparseArray.removeAt(size);
            }
        }
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        switch (this.a) {
            case 0:
                ((sn1) this.b).d(th);
                break;
            default:
                e07.p("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof w4e);
                ((rf3) this.b).accept(new bb0(1, (Surface) this.c));
                break;
        }
    }

    @Override // defpackage.hcf
    public int f(int i) {
        k2e k2eVar = (k2e) this.c;
        List arrayList = (List) ((SparseArray) k2eVar.a).get(i);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((SparseArray) k2eVar.a).put(i, arrayList);
        }
        zg9 zg9Var = (zg9) this.b;
        if (!arrayList.contains(zg9Var)) {
            arrayList.add(zg9Var);
        }
        return i;
    }

    @Override // defpackage.jtc
    public void g(yze yzeVar) {
        lse lseVar;
        if (yzeVar.v() == 0 && (yzeVar.v() & 128) != 0) {
            yzeVar.I(6);
            int iC = yzeVar.c() / 4;
            int i = 0;
            while (true) {
                lseVar = (lse) this.c;
                if (i >= iC) {
                    break;
                }
                wx1 wx1Var = (wx1) this.b;
                yzeVar.g(0, wx1Var.b, 4);
                wx1Var.q(0);
                int i2 = wx1Var.i(16);
                wx1Var.t(3);
                if (i2 == 0) {
                    wx1Var.t(13);
                } else {
                    int i3 = wx1Var.i(13);
                    if (lseVar.f.get(i3) == null) {
                        lseVar.f.put(i3, new ltc(new ope(lseVar, i3)));
                        lseVar.l++;
                    }
                }
                i++;
            }
            if (lseVar.a != 2) {
                lseVar.f.remove(0);
            }
        }
    }

    @Override // defpackage.g1e
    public int h(long j) {
        int i;
        Long lValueOf = Long.valueOf(j);
        int i2 = mze.a;
        List list = (List) this.c;
        int iBinarySearch = Collections.binarySearch(list, lValueOf);
        if (iBinarySearch < 0) {
            i = ~iBinarySearch;
        } else {
            int size = list.size();
            do {
                iBinarySearch++;
                if (iBinarySearch >= size) {
                    break;
                }
            } while (((Comparable) list.get(iBinarySearch)).compareTo(lValueOf) == 0);
            i = iBinarySearch;
        }
        if (i < list.size()) {
            return i;
        }
        return -1;
    }

    public void j(h75 h75Var, pse pseVar) {
        int i = 0;
        while (true) {
            ape[] apeVarArr = (ape[]) this.c;
            if (i >= apeVarArr.length) {
                return;
            }
            pseVar.a();
            pseVar.b();
            ape apeVarB = h75Var.B(pseVar.e, 3);
            vu5 vu5Var = (vu5) ((List) this.b).get(i);
            String str = vu5Var.A0;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            swb.d(strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "), z);
            String str2 = vu5Var.a;
            if (str2 == null) {
                pseVar.b();
                str2 = pseVar.f;
            }
            tu5 tu5Var = new tu5();
            tu5Var.a = str2;
            tu5Var.k = str;
            tu5Var.d = vu5Var.o;
            tu5Var.c = vu5Var.c;
            tu5Var.C = vu5Var.S0;
            tu5Var.m = vu5Var.C0;
            apeVarB.d(new vu5(tu5Var));
            apeVarArr[i] = apeVarB;
            i++;
        }
    }

    @Override // defpackage.g1e
    public long k(int i) {
        swb.e(i >= 0);
        List list = (List) this.c;
        swb.e(i < list.size());
        return ((Long) list.get(i)).longValue();
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        Bundle bundle;
        zgc zgcVar = (zgc) this.b;
        zgcVar.getClass();
        return (task.h() && (bundle = (Bundle) task.f()) != null && bundle.containsKey("google.messenger")) ? zgcVar.a((Bundle) this.c).l(mh4.o, g02.Z) : task;
    }

    public String m(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public void n(String str) {
        ((xwb) this.b).log("OKWSSignaling", str);
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public defpackage.zwb o(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r63v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:401)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:389)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:339)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        switch (this.a) {
            case 3:
                ((zhd) this.c).onError(th);
                break;
            default:
                try {
                    ((lk0) ((o73) this.c).c).accept(null, th);
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    th = new CompositeException(th, th2);
                }
                ((zhd) this.b).onError(th);
                break;
        }
    }

    public void p(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.b)) {
            map = new HashMap((Map) this.b);
        }
        synchronized (((Map) this.c)) {
            map2 = new HashMap((Map) this.c);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).Z(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((vde) entry2.getKey()).c(new ApiException(status));
            }
        }
    }

    @Override // defpackage.g1e
    public List q(long j) {
        int iE = mze.e(Long.valueOf(j), (List) this.c, false);
        return iE == -1 ? Collections.emptyList() : (List) ((List) this.b).get(iE);
    }

    public String toString() {
        switch (this.a) {
            case 10:
                Throwable th = (Throwable) this.c;
                return "ThreadDump(threadsCount=" + ((Map) this.b) + ", allStackTraces=" + (th != null ? jjd.Q(th) : null) + ")";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.g1e
    public int u() {
        return ((List) this.c).size();
    }

    public /* synthetic */ d4b(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public d4b() {
        this.a = 16;
        this.b = Collections.synchronizedMap(new WeakHashMap());
        this.c = Collections.synchronizedMap(new WeakHashMap());
    }

    public d4b(xwb xwbVar) {
        this.a = 15;
        this.b = xwbVar;
    }

    public d4b(Context context) {
        this.a = 8;
        a24.o(context);
        Resources resources = context.getResources();
        this.b = resources;
        this.c = resources.getResourcePackageName(fvb.common_google_play_services_unknown_issue);
    }

    public d4b(g4g g4gVar) {
        this.a = 17;
        this.c = new Handler(Looper.getMainLooper());
        this.b = g4gVar;
    }

    public d4b(t97 t97Var) {
        this.a = 12;
        t97 t97Var2 = mqc.e;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public d4b(List list) {
        this.a = 4;
        this.b = list;
        this.c = new ape[list.size()];
    }

    public d4b(lse lseVar) {
        this.a = 11;
        this.c = lseVar;
        this.b = new wx1(new byte[4], 4, 1, (byte) 0);
    }
}
