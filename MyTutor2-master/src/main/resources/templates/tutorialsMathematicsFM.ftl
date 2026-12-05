<!DOCTYPE html>
<html lang="en">

<#include "fragments/head.ftl">

<body>


<#include "fragments/header.ftl">

<main class="container py-4">

    <div class="offers-container">

        <div class="general-header">
            <h1 class="main-title">
                Mathematics Offers
            </h1>
            <p class="general-subtitle">Find tutoring services for mathematical topics</p>
        </div>

        <div class="div-search-bar">

            <form action="/tutorials/mathematicsFind" method="get">
                <div class="input-group">
                    <input type="text"
                           class="form-control"
                           name="searchTerm"
                           placeholder="Search for mathematical offers..."
                           value="${searchTerm!}">

                    <button class="btn-action primary custom-button-spacing" type="submit" id="button-addon2">Search</button>
                </div>
            </form>

        </div>

        <div class="offers-list-container">
            <div class="offers-list">
                <#list mathematicsTutorialsAsView as w>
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

                                    <button type="button" class="btn-addOrRemoveFromFavorite" data-bs-toggle="modal"
                                            data-bs-target="#emailModal-${w.id}">
                                        <i class="fas fa-user-graduate me-2" style="margin-right: 8px"></i> Send an
                                        Email to ${w.emailOfTheTutor}
                                    </button>

                                    <i class="fas fa-calendar-alt" style="margin-left: 0.7rem"></i>
                                    <p style="margin-left: 0.5rem">${w.getCreatedOn()}</p>
                                </div>

                                <form action="/tutorials/addToFavorite/${w.id}" method="post" style="display: inline">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn-addOrRemoveFromFavorite">
                                        <i class="fas fa-star" style="color: #007bff;"></i> add to favorite
                                    </button>
                                </form>

                            </div>

                        </div>

                        <#if !mathematicsTutorialsAsView?has_content>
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

    </div>

</main>

<#include "fragments/footer.ftl">

</body>

</html>