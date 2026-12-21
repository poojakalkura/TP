package BusinessReusablefunctions;

import java.util.Map;
import java.util.Random;

import org.json.JSONObject;

import Utils.JSONPayloadUtil;

public class LegistifyAPIHelper {

public static JSONObject prepareCreateClaimPayload(Map<String, Object> fieldOverrides) {


	// Step 1: Read base JSON template
	        JSONObject payload =
	                JSONPayloadUtil.readJson("createLegistify.json");

	        // Step 2: Generate unique ID (ONLY for this API)
	        payload.put("id", generateUniqueId());

	        // Step 3: Override remaining fields dynamically
	        for (Map.Entry<String, Object> entry : fieldOverrides.entrySet()) {
	            payload.put(entry.getKey(), entry.getValue());
	        }

	        return payload;
	    }


    public static long generateUniqueId() { 
    	int id =Constants.Constants.LegistifyID+1;
    	Constants.Constants.LegistifyID = id;
    	System.out.println("Updated id value: "+Constants.Constants.LegistifyID);
        return id;
    }


}
