package ru.ok.android.externcalls.sdk.api;

import defpackage.ak0;
import defpackage.ge1;
import defpackage.h67;
import defpackage.m67;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import ru.ok.android.api.json.JsonTypeMismatchException;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

/* loaded from: classes2.dex */
public class BatchInternalIdResponse {
    public static final h67 PARSER = new ak0(0);
    public final Map<ParticipantId, ge1> externalToInternalIdsMap;

    public BatchInternalIdResponse(Map<ParticipantId, ge1> map) {
        this.externalToInternalIdsMap = map;
    }

    public static BatchInternalIdResponse parse(m67 m67Var) throws JsonTypeMismatchException, IOException, NumberFormatException {
        HashMap map = new HashMap();
        m67Var.s();
        while (m67Var.hasNext()) {
            if (m67Var.T().equals("ids")) {
                readIdsArray(m67Var, map);
            } else {
                m67Var.z();
            }
        }
        m67Var.q();
        return new BatchInternalIdResponse(map);
    }

    private static ParticipantId readExternalId(m67 m67Var) throws JsonTypeMismatchException, IOException {
        m67Var.s();
        String strH = null;
        Boolean boolValueOf = null;
        while (m67Var.hasNext()) {
            String strT = m67Var.T();
            strT.getClass();
            if (strT.equals("id")) {
                strH = m67Var.H();
            } else if (strT.equals("ok_anonym")) {
                boolValueOf = Boolean.valueOf(m67Var.a0());
            } else {
                m67Var.z();
            }
        }
        m67Var.q();
        if (strH == null || boolValueOf == null) {
            return null;
        }
        return ParticipantId.withoutDeviceId(strH, boolValueOf.booleanValue());
    }

    private static void readIdMapping(m67 m67Var, Map<ParticipantId, ge1> map) throws JsonTypeMismatchException, IOException, NumberFormatException {
        m67Var.s();
        ge1 ge1VarA = null;
        ParticipantId externalId = null;
        while (m67Var.hasNext()) {
            String strT = m67Var.T();
            strT.getClass();
            if (strT.equals("external_user_id")) {
                externalId = readExternalId(m67Var);
            } else if (strT.equals("ok_user_id")) {
                ge1VarA = ge1.a(m67Var.H());
            } else {
                m67Var.z();
            }
        }
        m67Var.q();
        if (ge1VarA == null || externalId == null) {
            return;
        }
        map.put(externalId, ge1VarA);
    }

    private static void readIdsArray(m67 m67Var, Map<ParticipantId, ge1> map) throws JsonTypeMismatchException, IOException, NumberFormatException {
        m67Var.u();
        while (m67Var.hasNext()) {
            readIdMapping(m67Var, map);
        }
        m67Var.t();
    }
}
