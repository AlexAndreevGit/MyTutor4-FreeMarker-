<!DOCTYPE html>
<html lang="en">

<#include "fragments/head.ftl">

<body>


<#include "fragments/header.ftl">

<main class="container py-4">

    <div class="offers-container">

        <div class="profile-header">

            <div class="profile-avatar">
                <i class="fas fa-user-circle"></i>
            </div>

            <h1 class="profile-title">${userName}</h1>
            <p class="profile-subtitle">${userEmail}</p>
        </div>

        <div class="div-home">
            <div class="profile-stats">

                <div class="stat-card">

                    <div class="stat-icon">
                        <i class="fas fa-book"></i>
                    </div>

                    <div class="stat-content">
                        <h3 class="stat-value">${numberOfClasses}</h3>
                        <p class="stat-label">Classes</p>
                    </div>

                </div>

                <div class="stat-card">

                    <div class="stat-icon">
                        <i class="fas fa-euro-sign"></i>
                    </div>

                    <div class="stat-content">
                        <h3 class="stat-value">${averagePriceEUR} EUR</h3>
                        <p class="stat-label">Avg. Price (EUR)</p>
                    </div>

                </div>

                <div class="stat-card">

                    <div class="stat-icon">
                        <i class="fas fa-money-bill-wave"></i>
                    </div>

                    <div class="stat-content">
                        <h3 class="stat-value">${averagePriceBGN} Leva</h3>
                        <p class="stat-label">Avg. Price (BGN)</p>
                    </div>

                </div>

            </div>
        </div>

        <div class="offers-list-container">

            <div class="section-header">
                <h2 style="padding-right: 5px">
                    <i class="fas fa-clipboard-list me-2" style="color: #6366f1;"></i>
                    My Tutoring Offers
                </h2>

                <a href="/tutorials/add" class="btn-action secondary">
                    <i class="fas fa-plus-circle"></i> Add New Offer
                </a>

            </div>

            <div class="offers-list">
                <#list submittedByMeTutorialsAsView as w>
                    <div class="offer-card">

                        <div class="offer-card-content">
                            <div class="offer-header">
                                <h4 class="offer-title">${w.name}</h4>
                                <div class="offer-price">
                                    <span>${w.price}</span>
                                    <span> EUR </span>
                                    <span class="price-per">per hour</span>
                                </div>
                            </div>

                            <div class="offer-body">
                                <p class="offer-description">${w.description}</p>
                            </div>

                            <div class="offer-footer">

                                <div class="offer-tutor">

                                    <i class="fas fa-user-graduate me-2" style="margin-right: 8px"></i>
                                    <p style="margin-right: 40px">${w.emailOfTheTutor}</p>

                                    <i class="fas fa-calendar-alt" style="margin-right: 8px"></i>
                                    <p>${w.getCreatedOn()}</p>
                                </div>

                            </div>

                            <div class="offer-actions">

                                <form action="/tutorials/edit/${w.id}" method="post" style="display: inline">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn-addOrRemoveFromFavorite">
                                        <i class="fas fa-wrench" style="margin-right: 6px;"></i>Edit
                                    </button>
                                </form>


                                <form action="/tutorials/removeFromMyOffers/${w.id}" method="post"
                                      style="display: inline"
                                      onsubmit="return confirm('Are you sure you want to delete this offer?')">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn-addOrRemoveFromFavorite">
                                        <i class="fas fa-trash-alt" style="margin-right: 6px;"></i>Remove
                                    </button>
                                </form>


                            </div>

                        </div>

                        <#if !submittedByMeTutorialsAsView?has_content>
                            <div class="no-off">
                                <i class="fas fa-search fa-3x mb-3"></i>
                                <h3>No mathematics offers available</h3>
                                <p>Check back later or explore other subject areas.</p>
                            </div>
                        </#if>


                    </div>

                </#list>

            </div>

        </div>

        <div class="offers-list-container">

            <div class="section-header">
                <h2 style="padding-right: 5px">
                    <i class="fas fa-star" style="color: #6366f1;"></i>
                    My favorite Tutoring Offers
                </h2>

            </div>

            <div class="offers-list">
                <#list myFavoriteTutoringOffersAsDTO as w>
                    <div class="offer-card">

                        <div class="offer-card-content">
                            <div class="offer-header">
                                <h4 class="offer-title">${w.name}</h4>
                                <div class="offer-price">
                                    <span>${w.price}</span>
                                    <span> EUR </span>
                                    <span class="price-per">per hour</span>
                                </div>
                            </div>

                            <div class="offer-body">
                                <p class="offer-description">${w.description}</p>
                            </div>

                            <div class="offer-footer">

                                <div class="offer-tutor">

                                    <i class="fas fa-user-graduate me-2" style="margin-right: 8px"></i>
                                    <p style="margin-right: 40px">${w.emailOfTheTutor}</p>

                                    <i class="fas fa-calendar-alt" style="margin-right: 8px"></i>
                                    <p>${w.getCreatedOn()}</p>
                                </div>

                            </div>

                            <div class="offer-actions">

                                <form action="/tutorials/removeOfferFromFavorite/${w.id}" method="post"
                                      style="display: inline">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn-addOrRemoveFromFavorite">
                                        <i class="fas fa-trash-alt" style="margin-right: 6px;"></i>Remove
                                    </button>
                                </form>

                            </div>

                        </div>

                        <#if !myFavoriteTutoringOffersAsDTO?has_content>
                            <div class="no-off">
                                <i class="fas fa-search fa-3x mb-3"></i>
                                <h3>No mathematics offers available</h3>
                                <p>Check back later or explore other subject areas.</p>
                            </div>
                        </#if>


                    </div>

                </#list>

            </div>

        </div>


        <div class="div-home-padding-1rem" style="max-width: 1000px;">

            <div style="display: flex ">
                <p class="subject-description" style="padding-top: 1.2rem">Account termination is permanent and cannot
                    be
                    undone.</p>

                <div style="text-align: right;">
                    <form action="/users/delete-account" method="post">

                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">

                        <button type="submit" class="button-delete-account"
                                onclick="return confirm('Are you sure you want to delete your account? This action cannot be undone.')">
                            <i class="fas fa-trash-alt" style="margin-right: 8px;"></i> Delete account
                        </button>
                    </form>
                </div>
            </div>

        </div>

    </div>


</main>

<#include "fragments/footer.ftl">

</body>

</html>