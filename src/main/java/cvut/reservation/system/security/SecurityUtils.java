package cvut.reservation.system.security;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.security.model.AuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.core.userdetails.UserDetails;

public class SecurityUtils {

    /**
     * Returns current user
     */
    public static Customer getCurrrentUser() {
        final SecurityContext context = SecurityContextHolder.getContext();
        assert context != null;
        final UserDetails userDetails = (UserDetails) context.getAuthentication().getDetails();
        //return userDetails.getUser; //je potreba mit namedQuery (asi]
        return null;
    }

    /**
     * Returns details of current user
     */
    public static UserDetails getCurrentUserDetails() {
        final SecurityContext context = SecurityContextHolder.getContext();
        if (context.getAuthentication() != null && context.getAuthentication().getDetails() instanceof UserDetails) {
            return (UserDetails) context.getAuthentication().getDetails();
        }
        return null;
    }

    /**
     * creates an authentication token baed on the specific user details and sets it to the current thread's security context
     *
     * @param userDetails = details of current user
     * @return the generated authentication token
     */
    public static AuthenticationToken setCurrentUser(UserDetails userDetails) {
        final AuthenticationToken token = new AuthenticationToken(userDetails.getAuthorities(), userDetails);
        token.setAuthenticated(true);

        final SecurityContext context = new SecurityContextImpl();
        context.setAuthentication(token);
        SecurityContextHolder.setContext(context);
        return token;
    }

    /**
     * @return whether current authentication is anonymous
     */
    public static boolean isAuthenticatedAnonymously() {
        return getCurrentUserDetails() == null;
    }


}
