package defpackage;

import android.R;
import android.content.Context;
import android.database.Cursor;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.Size;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j8e implements pz3, bf8, go4, h25, a7e, Provider {
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ j8e(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
    }

    public static void B(long j, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    public static void k(ge1 ge1Var, ke1 ke1Var, HashMap map) {
        map.put("participant_id", ge1Var.c());
        if (ke1Var != null) {
            if (ke1Var.b()) {
                wia wiaVar = ke1Var.j;
                map.put("participant_accept_peer_id", wiaVar.a);
                map.put("participant_accept_peer_type", wiaVar.b);
            }
            map.put("participant_connected", Boolean.toString(ke1Var.g));
            ac9 ac9Var = ke1Var.b;
            int iOrdinal = ac9Var.a.ordinal();
            if (iOrdinal == 0) {
                map.put("participant_audio_option_state", "UNMUTE");
            } else if (iOrdinal == 1) {
                map.put("participant_audio_option_state", "MUTE");
            } else if (iOrdinal == 2 || iOrdinal == 3) {
                map.put("participant_audio_option_state", "MUTE_PERMANENT");
            }
            int iOrdinal2 = ac9Var.b.ordinal();
            if (iOrdinal2 == 0) {
                map.put("participant_video_option_state", "UNMUTE");
            } else if (iOrdinal2 == 1) {
                map.put("participant_video_option_state", "MUTE");
            } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                map.put("participant_video_option_state", "MUTE_PERMANENT");
            }
            int iOrdinal3 = ac9Var.c.ordinal();
            if (iOrdinal3 == 0) {
                map.put("participant_screenshare_option_state", "UNMUTE");
            } else if (iOrdinal3 == 1) {
                map.put("participant_screenshare_option_state", "MUTE");
            } else if (iOrdinal3 == 2 || iOrdinal3 == 3) {
                map.put("participant_screenshare_option_state", "MUTE_PERMANENT");
            }
            cc9 cc9Var = ke1Var.c;
            map.put("participant_audio_enabled", String.valueOf(cc9Var.e));
            map.put("participant_video_enabled", String.valueOf(cc9Var.f));
            map.put("participant_screen_cast_enabled", String.valueOf(cc9Var.b));
        }
    }

    @Override // defpackage.go4
    public void A(int i, re8 re8Var) {
        if (t(i, re8Var)) {
            ((eo4) this.c).f();
        }
    }

    public hj0 C(List list) {
        ArrayList arrayListL = l(list);
        if (arrayListL.size() < 2) {
            return (hj0) gwf.s(arrayListL, null);
        }
        Collections.sort(arrayListL, new yz(4));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((hj0) arrayListL.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayListL.size()) {
                break;
            }
            hj0 hj0Var = (hj0) arrayListL.get(i3);
            if (i2 == hj0Var.c) {
                arrayList.add(new Pair(hj0Var.b, Integer.valueOf(hj0Var.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (hj0) arrayListL.get(0);
            }
        }
        HashMap map = (HashMap) this.c;
        hj0 hj0Var2 = (hj0) map.get(arrayList);
        if (hj0Var2 == null) {
            List listSubList = arrayListL.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < listSubList.size(); i5++) {
                i4 += ((hj0) listSubList.get(i5)).d;
            }
            int iNextInt = ((Random) this.o).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i >= listSubList.size()) {
                    hj0Var2 = (hj0) gwf.t(listSubList);
                    break;
                }
                hj0 hj0Var3 = (hj0) listSubList.get(i);
                i6 += hj0Var3.d;
                if (iNextInt < i6) {
                    hj0Var2 = hj0Var3;
                    break;
                }
                i++;
            }
            map.put(arrayList, hj0Var2);
        }
        return hj0Var2;
    }

    @Override // defpackage.bf8
    public void D(int i, re8 re8Var, i78 i78Var) {
        if (t(i, re8Var)) {
            ((af8) this.b).c(x(i78Var));
        }
    }

    @Override // defpackage.bf8
    public void E(int i, re8 re8Var, i78 i78Var) {
        if (t(i, re8Var)) {
            ((af8) this.b).m(x(i78Var));
        }
    }

    @Override // defpackage.go4
    public void F(int i, re8 re8Var) {
        if (t(i, re8Var)) {
            ((eo4) this.c).c();
        }
    }

    public void G(of3 of3Var, of3 of3Var2) {
        c97 c97Var = (c97) this.o;
        if (c97Var == null || c97Var.h()) {
            ms9 ms9VarD = ((oy) ((List) this.b).get(0)).d();
            mbe mbeVar = (mbe) ((nj4) this.a).get();
            mbeVar.getClass();
            ov9 ov9VarR = ms9VarD.r(((nbe) mbeVar).a());
            c97 c97Var2 = new c97(of3Var, of3Var2, z3d.i);
            ov9VarR.a(c97Var2);
            this.o = c97Var2;
        }
    }

    @Override // defpackage.go4
    public void H(int i, re8 re8Var) {
        if (t(i, re8Var)) {
            ((eo4) this.c).b();
        }
    }

    public void I() {
        int iJ;
        int i = R.id.accessibilityActionPageLeft;
        ViewPager2 viewPager2 = (ViewPager2) this.o;
        eaf.h(viewPager2, R.id.accessibilityActionPageLeft);
        eaf.e(viewPager2, 0);
        eaf.h(viewPager2, R.id.accessibilityActionPageRight);
        eaf.e(viewPager2, 0);
        eaf.h(viewPager2, R.id.accessibilityActionPageUp);
        eaf.e(viewPager2, 0);
        eaf.h(viewPager2, R.id.accessibilityActionPageDown);
        eaf.e(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iJ = viewPager2.getAdapter().j()) == 0 || !viewPager2.J0) {
            return;
        }
        int orientation = viewPager2.getOrientation();
        sbf sbfVar = (sbf) this.b;
        rbf rbfVar = (rbf) this.a;
        if (orientation != 0) {
            if (viewPager2.o < iJ - 1) {
                eaf.i(viewPager2, new g4(R.id.accessibilityActionPageDown), rbfVar);
            }
            if (viewPager2.o > 0) {
                eaf.i(viewPager2, new g4(R.id.accessibilityActionPageUp), sbfVar);
                return;
            }
            return;
        }
        boolean z = viewPager2.y0.H() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.o < iJ - 1) {
            eaf.i(viewPager2, new g4(i2), rbfVar);
        }
        if (viewPager2.o > 0) {
            eaf.i(viewPager2, new g4(i), sbfVar);
        }
    }

    @Override // defpackage.bf8
    public void K(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (t(i, re8Var)) {
            ((af8) this.b).g(xi7Var, x(i78Var));
        }
    }

    @Override // defpackage.bf8
    public void L(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (t(i, re8Var)) {
            ((af8) this.b).l(xi7Var, x(i78Var));
        }
    }

    @Override // defpackage.h25
    public ExecutorService a() {
        return (ExecutorService) ((r7e) this.c).getValue();
    }

    @Override // defpackage.h25
    public ExecutorService b() {
        return ((x4a) ((t97) this.a).getValue()).c();
    }

    @Override // defpackage.h25
    public ExecutorService c() {
        return (ExecutorService) ((r7e) this.o).getValue();
    }

    @Override // defpackage.h25
    public ExecutorService d() {
        return (ExecutorService) ((r7e) this.b).getValue();
    }

    @Override // defpackage.bf8
    public void e(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (t(i, re8Var)) {
            ((af8) this.b).e(xi7Var, x(i78Var));
        }
    }

    @Override // defpackage.h25
    public ExecutorService f() {
        return (ExecutorService) ((r7e) this.b).getValue();
    }

    @Override // defpackage.go4
    public void g(int i, re8 re8Var, Exception exc) {
        if (t(i, re8Var)) {
            ((eo4) this.c).e(exc);
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        Context context = (Context) ((Provider) this.a).get();
        a15 a15Var = (a15) ((Provider) this.b).get();
        pa0 pa0Var = (pa0) ((Provider) this.c).get();
        return new i37(context, a15Var, pa0Var);
    }

    @Override // defpackage.pz3
    public List h(long j, rg6 rg6Var, int i, int i2, long j2, long j3) {
        ArrayList arrayList = new ArrayList();
        to8 to8Var = (to8) this.b;
        hb2 hb2Var = (hb2) this.a;
        i22 i22Var = (i22) this.c;
        if (i > 0) {
            long j4 = i22Var.a;
            hb2Var.getClass();
            ArrayList arrayListL = ((hz3) to8Var.a).c.l(j4, j, (Set) this.o, Integer.valueOf(i), true);
            arrayList.addAll(!arrayListL.isEmpty() ? hb2Var.f.b(arrayListL) : Collections.emptyList());
        }
        if (i2 > 0) {
            long j5 = i22Var.a;
            hb2Var.getClass();
            ArrayList arrayListL2 = ((hz3) to8Var.a).c.l(j5, j, (Set) this.o, Integer.valueOf(i2), false);
            arrayList.addAll(!arrayListL2.isEmpty() ? hb2Var.f.b(arrayListL2) : Collections.emptyList());
        }
        return new ArrayList(arrayList);
    }

    @Override // defpackage.h25
    public ExecutorService i() {
        return (ExecutorService) ((r7e) this.b).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    public ope j(JSONObject jSONObject) throws JSONException {
        hw4 hw4VarS0;
        JSONObject jSONObjectOptJSONObject;
        ((jk9) this.b).getClass();
        w2d w2dVarQ = jk9.q(jSONObject);
        int iOptInt = jSONObject.optInt("participantCount", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("addedParticipantIds");
        hw4 hw4Var = hw4.a;
        zja zjaVar = (zja) this.c;
        List listA = jSONArrayOptJSONArray != null ? zjaVar.a(jSONArrayOptJSONArray) : hw4Var;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("removedParticipantMarkers");
        if (jSONArrayOptJSONArray2 != null) {
            zjaVar.getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArrayOptJSONArray2.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                try {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("GRID");
                } catch (JSONException e) {
                    zjaVar.a.logException("ParticipantParser", "Can't parse id from " + jSONObject2, e);
                }
                ge1 ge1VarA = jSONObjectOptJSONObject == null ? null : ge1.a(jSONObjectOptJSONObject.getString("id"));
                if (ge1VarA != null) {
                    linkedHashSet.add(ge1VarA);
                }
            }
            hw4VarS0 = o23.s0(linkedHashSet);
        } else {
            hw4VarS0 = hw4Var;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("addedParticipants");
        return new ope(w2dVarQ, iOptInt, listA, jSONArrayOptJSONArray3 != null ? ((stf) this.o).G(jSONArrayOptJSONArray3, w2dVarQ) : null, hw4VarS0);
    }

    public ArrayList l(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.a;
        B(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.b;
        B(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            hj0 hj0Var = (hj0) list.get(i);
            if (!map.containsKey(hj0Var.b) && !map2.containsKey(Integer.valueOf(hj0Var.c))) {
                arrayList.add(hj0Var);
            }
        }
        return arrayList;
    }

    public void m(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((kgd) this.b).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public e13 n() {
        e13 e13Var;
        ov0 ov0Var;
        ev3 ev3Var;
        boolean z;
        do {
            synchronized (this) {
                Iterator it = ((LinkedHashSet) this.o).iterator();
                e13Var = null;
                if (it.hasNext()) {
                    ov0Var = (ov0) it.next();
                    it.remove();
                } else {
                    ov0Var = null;
                }
            }
            if (ov0Var == null) {
                return null;
            }
            lr7 lr7Var = (lr7) ((fv3) this.b);
            lr7Var.getClass();
            synchronized (lr7Var) {
                try {
                    ev3Var = (ev3) lr7Var.b.M(ov0Var);
                    if (ev3Var != null) {
                        ev3 ev3Var2 = (ev3) lr7Var.c.M(ov0Var);
                        ev3Var2.getClass();
                        ez3.o(ev3Var2.c == 0);
                        e13Var = ev3Var2.b;
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                lr7.e(ev3Var);
            }
        } while (e13Var == null);
        return e13Var;
    }

    public Size[] o(int i) {
        HashMap map = (HashMap) this.c;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((fzd) this.a).b).getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return outputSizes;
        }
        Size[] sizeArrP = ((qe4) this.b).p(outputSizes, i);
        map.put(Integer.valueOf(i), sizeArrP);
        return (Size[]) sizeArrP.clone();
    }

    public int p() {
        boolean z = (((fca) ((k40) this.a).o).X.a & 1) != 0;
        hca hcaVar = (hca) this.c;
        if (z) {
            return hcaVar.getMeasuredHeight();
        }
        return me4.p(12, dh4.c().getDisplayMetrics().density, ((b7e) this.o).getMeasuredHeight() - hcaVar.getMeasuredHeight());
    }

    public int q() {
        if ((((fca) ((k40) this.a).o).X.a & 1) != 0) {
            return 0;
        }
        return ((b7e) this.o).getMeasuredHeight();
    }

    public i8e r(btf btfVar) {
        pec pecVarA = pec.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        String str = btfVar.a;
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        pecVarA.j(2, btfVar.b);
        aec aecVar = (aec) this.a;
        aecVar.b();
        i8e i8eVar = null;
        String string = null;
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "work_spec_id");
            int iO2 = gp0.o(cursorO, "generation");
            int iO3 = gp0.o(cursorO, "system_id");
            if (cursorO.moveToFirst()) {
                if (!cursorO.isNull(iO)) {
                    string = cursorO.getString(iO);
                }
                i8eVar = new i8e(string, cursorO.getInt(iO2), cursorO.getInt(iO3));
            }
            return i8eVar;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public void s(i8e i8eVar) {
        aec aecVar = (aec) this.a;
        aecVar.b();
        aecVar.c();
        try {
            ((sh) this.b).C(i8eVar);
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }

    public boolean t(int i, re8 re8Var) {
        re8 re8VarP;
        u83 u83Var = (u83) this.o;
        if (re8Var != null) {
            re8VarP = u83Var.p(this.a, re8Var);
            if (re8VarP == null) {
                return false;
            }
        } else {
            re8VarP = null;
        }
        u83Var.getClass();
        af8 af8Var = (af8) this.b;
        if (af8Var.b != i || !mze.a((re8) af8Var.c, re8VarP)) {
            this.b = new af8((CopyOnWriteArrayList) u83Var.c.d, i, re8VarP, 0L);
        }
        eo4 eo4Var = (eo4) this.c;
        if (eo4Var.a == i && mze.a(eo4Var.b, re8VarP)) {
            return true;
        }
        this.c = new eo4(u83Var.d.c, i, re8VarP);
        return true;
    }

    @Override // defpackage.bf8
    public void u(int i, re8 re8Var, xi7 xi7Var, i78 i78Var, IOException iOException, boolean z) {
        if (t(i, re8Var)) {
            ((af8) this.b).j(xi7Var, x(i78Var), iOException, z);
        }
    }

    @Override // defpackage.go4
    public void v(int i, re8 re8Var) {
        if (t(i, re8Var)) {
            ((eo4) this.c).a();
        }
    }

    @Override // defpackage.go4
    public void w(int i, re8 re8Var, int i2) {
        if (t(i, re8Var)) {
            ((eo4) this.c).d(i2);
        }
    }

    public i78 x(i78 i78Var) {
        ((u83) this.o).getClass();
        long j = i78Var.e;
        long j2 = i78Var.e;
        long j3 = i78Var.f;
        if (j2 == j && j3 == j3) {
            return i78Var;
        }
        return new i78(i78Var.a, i78Var.b, (vu5) i78Var.g, i78Var.c, i78Var.d, j2, j3);
    }

    public void y() {
        k40 k40Var = (k40) this.a;
        ViewGroup viewGroup = (ViewGroup) ((WeakReference) k40Var.c).get();
        if (viewGroup != null) {
            viewGroup.post(new hg9(k40Var, 5, (l7c) this.b));
        }
        Handler handler = nba.a;
        AtomicBoolean atomicBoolean = nba.d;
        if (atomicBoolean.compareAndSet(false, true)) {
            mba mbaVar = nba.b;
            if (mbaVar != null ? hhd.f(mbaVar.b.get(), (kba) k40Var.w0) : false) {
                nba.b = null;
                if (nba.c != null) {
                    nba.d();
                }
            }
            atomicBoolean.set(false);
        }
    }

    public void z(RecyclerView recyclerView) {
        recyclerView.setImportantForAccessibility(2);
        this.c = new mbf(1, this);
        ViewPager2 viewPager2 = (ViewPager2) this.o;
        if (viewPager2.getImportantForAccessibility() == 0) {
            viewPager2.setImportantForAccessibility(1);
        }
    }

    public j8e(int i) {
        switch (i) {
            case 7:
                this.a = new o0b(10);
                this.b = new kgd(0);
                this.c = new ArrayList();
                this.o = new HashSet();
                break;
            case 11:
                this.a = new otf(28);
                this.b = new f2b(1);
                this.c = new mn(29);
                this.o = new e3(23);
                break;
            default:
                Random random = new Random();
                this.c = new HashMap();
                this.o = random;
                this.a = new HashMap();
                this.b = new HashMap();
                break;
        }
    }

    public j8e(cg cgVar, fv3 fv3Var) {
        this.a = cgVar;
        this.b = fv3Var;
        this.o = new LinkedHashSet();
        this.c = new wwc(1, this);
    }

    public j8e(nj4 nj4Var, ArrayList arrayList, ArrayList arrayList2) {
        this.a = nj4Var;
        this.b = arrayList;
        this.c = arrayList2;
    }
}
